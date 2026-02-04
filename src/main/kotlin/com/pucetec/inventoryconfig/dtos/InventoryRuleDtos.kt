package com.pucetec.inventoryconfig.dtos

import jakarta.validation.constraints.NotBlank

data class InventoryRuleRequest(
    @field:NotBlank(message = "Name is required")
    val name: String,
    val description: String?,
    val isActive: Boolean? = true
)

data class InventoryRuleResponse(
    val id: Long,
    val name: String,
    val description: String?,
    val isActive: Boolean,
    val updatedBy: String,
    val updatedAt: String
)