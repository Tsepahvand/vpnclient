package com.tamtunnel.app.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "subscriptions")
data class SubscriptionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val url: String,
    val type: String = "base64", // base64, json, clash, singbox
    val autoUpdate: Boolean = true,
    val updateInterval: Int = 86400, // seconds
    val lastUpdate: Long = 0L,
    val createdAt: Long = System.currentTimeMillis()
)
