package com.pucetec.inventoryconfig.repositories

import com.pucetec.inventoryconfig.entities.InventoryRule
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface InventoryRuleRepository : JpaRepository<InventoryRule, Long> {
    fun findByIsActiveTrue(): List<InventoryRule>
}