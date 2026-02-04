package com.pucetec.inventoryconfig.configuration

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter
import org.springframework.security.web.SecurityFilterChain

@Configuration
@EnableWebSecurity
class SecurityConfig {

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .csrf { it.disable() }
            .cors { it.disable() }
            .authorizeHttpRequests { auth ->
                auth.requestMatchers("/public/**").permitAll()

                auth.requestMatchers(HttpMethod.POST, "/api/rules/**").hasRole("ADMIN")
                auth.requestMatchers(HttpMethod.PUT, "/api/rules/**").hasRole("ADMIN")
                auth.requestMatchers(HttpMethod.PATCH, "/api/rules/**").hasRole("ADMIN")
                auth.requestMatchers(HttpMethod.DELETE, "/api/rules/**").hasRole("ADMIN")

                auth.requestMatchers("/api/rules/**").authenticated()

                auth.anyRequest().authenticated()
            }
            .oauth2ResourceServer { oauth2 ->
                oauth2.jwt { jwt ->
                    jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())
                }
            }
            .sessionManagement {
                it.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            }

        return http.build()
    }

    @Bean
    fun jwtAuthenticationConverter(): JwtAuthenticationConverter {
        val converter = JwtAuthenticationConverter()
        converter.setJwtGrantedAuthoritiesConverter { jwt ->
            val groups = jwt.claims["cognito:groups"] as? List<String> ?: emptyList()
            groups.map { groupName ->
                SimpleGrantedAuthority("ROLE_$groupName")
            }
        }
        return converter
    }
}