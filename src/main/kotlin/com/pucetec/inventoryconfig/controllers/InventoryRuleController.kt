package com.pucetec.inventoryconfig.controllers

import com.pucetec.inventoryconfig.dtos.InventoryRuleRequest
import com.pucetec.inventoryconfig.dtos.InventoryRuleResponse
import com.pucetec.inventoryconfig.services.InventoryRuleService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/rules")
class InventoryRuleController(
    private val service: InventoryRuleService
) {

    @GetMapping
    fun getAll(): List<InventoryRuleResponse> = service.getAllRules()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): InventoryRuleResponse = service.getRuleById(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody request: InventoryRuleRequest): InventoryRuleResponse {
        return service.createRule(request)
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @Valid @RequestBody request: InventoryRuleRequest
    ): InventoryRuleResponse {
        return service.updateRule(id, request)
    }

    @PatchMapping("/{id}/toggle")
    fun toggle(@PathVariable id: Long): InventoryRuleResponse {
        return service.toggleStatus(id)
    }
}