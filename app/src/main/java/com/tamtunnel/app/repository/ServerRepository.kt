package com.tamtunnel.app.repository

import com.tamtunnel.app.config.ConfigSerializer
import com.tamtunnel.app.config.model.*
import com.tamtunnel.app.database.dao.ServerDao
import com.tamtunnel.app.database.entity.ServerEntity
import com.tamtunnel.app.utils.PreferencesManager
import kotlinx.coroutines.flow.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ServerRepository @Inject constructor(
    private val serverDao: ServerDao,
    private val preferencesManager: PreferencesManager,
    private val configSerializer: ConfigSerializer
) {
    fun getAllServers(): Flow<List<ServerEntity>> = serverDao.getAllServers()

    fun getSelectedServer(): Flow<ServerEntity?> = combine(
        preferencesManager.selectedServerId,
        serverDao.getAllServers()
    ) { selectedId, servers ->
        if (selectedId > 0) servers.firstOrNull { it.id == selectedId } else null
    }

    fun getServersBySubscription(subscriptionId: Long): Flow<List<ServerEntity>> =
        serverDao.getServersBySubscription(subscriptionId)

    suspend fun addServer(config: ProxyConfig, subscriptionId: Long? = null, groupName: String? = null): Long {
        val entity = ServerEntity(
            name = config.remark ?: "${config.address}:${config.port}",
            address = config.address,
            port = config.port,
            protocol = protocolName(config),
            configJson = configSerializer.toJson(config),
            subscriptionId = subscriptionId,
            groupName = groupName
        )
        return serverDao.insert(entity)
    }

    suspend fun addServers(configs: List<ProxyConfig>, subscriptionId: Long, groupName: String?) {
        serverDao.deleteBySubscription(subscriptionId)
        configs.forEach { addServer(it, subscriptionId, groupName) }
    }

    suspend fun updateServer(entity: ServerEntity) {
        serverDao.update(entity)
    }

    suspend fun updatePing(id: Long, ping: Long) {
        serverDao.updatePing(id, ping)
    }

    suspend fun deleteServer(id: Long) {
        serverDao.deleteById(id)
    }

    suspend fun selectServer(id: Long) {
        preferencesManager.setSelectedServer(id)
    }

    suspend fun getServerById(id: Long): ServerEntity? = serverDao.getServerById(id)

    suspend fun duplicateServer(id: Long): Long? {
        val server = serverDao.getServerById(id) ?: return null
        return serverDao.insert(server.copy(id = 0, name = "${server.name} (copy)"))
    }

    fun getConfigFromEntity(entity: ServerEntity): ProxyConfig? =
        configSerializer.fromJson(entity.configJson)

    fun serializeConfig(config: ProxyConfig): String = configSerializer.toJson(config)

    private fun protocolName(config: ProxyConfig) = when (config) {
        is VLessConfig -> "vless"
        is VMessConfig -> "vmess"
        is TrojanConfig -> "trojan"
        is ShadowsocksConfig -> "shadowsocks"
        else -> "unknown"
    }
}
