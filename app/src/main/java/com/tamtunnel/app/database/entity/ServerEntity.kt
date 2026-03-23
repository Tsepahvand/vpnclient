package com.tamtunnel.app.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "servers")
data class ServerEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val address: String,
    val port: Int,
    val protocol: String, // vless, vmess, trojan, shadowsocks
    val configJson: String,
    val subscriptionId: Long? = null,
    val groupName: String? = null,
    val ping: Long = -1L,
    val lastConnected: Long = 0L,
    val createdAt: Long = System.currentTimeMillis()
)
