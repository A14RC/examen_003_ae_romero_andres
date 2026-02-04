package com.pucetec.inventoryconfig.services

import com.pucetec.inventoryconfig.dtos.InventoryRuleRequest
import com.pucetec.inventoryconfig.dtos.InventoryRuleResponse
import com.pucetec.inventoryconfig.exceptions.NotFoundException
import com.pucetec.inventoryconfig.exceptions.UnauthorizedActionException
import com.pucetec.inventoryconfig.mappers.InventoryRuleMapper
import com.pucetec.inventoryconfig.repositories.InventoryRuleRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class InventoryRuleService(
    private val repository: InventoryRuleRepository
) {

    private fun getCurrentUserId(): String {
        val authentication = SecurityContextHolder.getContext().authentication
        if (authentication == null || authentication.principal !is Jwt) {
            throw UnauthorizedActionException("Invalid user credentials in token")
        }
        val jwt = authentication.principal as Jwt
        return jwt.claims["sub"] as? String
            ?: throw UnauthorizedActionException("Token missing 'sub' claim")
    }

    fun getAllRules(): List<InventoryRuleResponse> {
        return repository.findAll().map { InventoryRuleMapper.toResponse(it) }
    }

    fun getRuleById(id: Long): InventoryRuleResponse {
        val rule = repository.findById(id)
            .orElseThrow { NotFoundException("Rule not found with id $id") }
        return InventoryRuleMapper.toResponse(rule)
    }

    fun createRule(request: InventoryRuleRequest): InventoryRuleResponse {
        val userId = getCurrentUserId()
        val entity = InventoryRuleMapper.toEntity(request, userId)
        val saved = repository.save(entity)
        return InventoryRuleMapper.toResponse(saved)
    }

    fun updateRule(id: Long, request: InventoryRuleRequest): InventoryRuleResponse {
        val userId = getCurrentUserId()
        val existing = repository.findById(id)
            .orElseThrow { NotFoundException("Rule not found with id $id") }

        existing.name = request.name
        existing.description = request.description
        existing.isActive = request.isActive ?: existing.isActive
        existing.updatedBy = userId
        existing.updatedAt = LocalDateTime.now()

        val saved = repository.save(existing)
        return InventoryRuleMapper.toResponse(saved)
    }

    fun toggleStatus(id: Long): InventoryRuleResponse {
        val userId = getCurrentUserId()
        val existing = repository.findById(id)
            .orElseThrow { NotFoundException("Rule not found with id $id") }

        existing.isActive = !existing.isActive
        existing.updatedBy = userId
        existing.updatedAt = LocalDateTime.now()

        val saved = repository.save(existing)
        return InventoryRuleMapper.toResponse(saved)
    }
}