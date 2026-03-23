package com.tamtunnel.app.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_rules")
data class AppRuleEntity(
    @PrimaryKey
    val packageName: String,
    val bypassVpn: Boolean, // true = app bypasses VPN
    val updatedAt: Long = System.currentTimeMillis()
)
