# Examen Parcial 3: Inventory Config Service

**Estudiante:** Andrés Romero  
**Curso:** Arquitectura Empresarial  
**Repositorio:** examen_003_ae_romero_andres

---

## Descripción
Microservicio seguro con **Spring Boot 3**, **Kotlin** y **AWS Cognito**. Implementa arquitectura limpia (Controller-Service-Repository) y auditoría de seguridad.

## Ejecución
1. Configurar DB en `src/main/resources/application.yaml`.
2. Ejecutar: `./gradlew bootRun`
3. Base de Datos requerida: `inventory_db` (PostgreSQL).

## Endpoints
* **Público:** `GET /public/health`
* **Autenticado:** `GET /api/rules`
* **Admin:** `POST /api/rules` (Requiere grupo 'ADMIN' en Cognito).

## Auditoría
* **UpdatedBy:** Se llena automáticamente con el claim `sub` del token JWT.
* **Roles:** Se mapean desde el claim `cognito:groups`.