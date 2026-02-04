package com.pucetec.inventoryconfig.mappers

import com.pucetec.inventoryconfig.dtos.InventoryRuleRequest
import com.pucetec.inventoryconfig.dtos.InventoryRuleResponse
import com.pucetec.inventoryconfig.entities.InventoryRule
import java.time.LocalDateTime

object InventoryRuleMapper {

    fun toEntity(dto: InventoryRuleRequest, userId: String): InventoryRule {
        return InventoryRule(
            name = dto.name,
            description = dto.description,
            isActive = dto.isActive ?: true,
            updatedBy = userId,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )
    }

    fun toResponse(entity: InventoryRule): InventoryRuleResponse {
        return InventoryRuleResponse(
            id = entity.id,
            name = entity.name,
            description = entity.description,
            isActive = entity.isActive,
            updatedBy = entity.updatedBy,
            updatedAt = entity.updatedAt.toString()
        )
    }
}