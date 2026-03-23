package com.tamtunnel.app.repository

import com.tamtunnel.app.config.model.ProxyConfig
import com.tamtunnel.app.database.dao.ServerDao
import com.tamtunnel.app.database.dao.SubscriptionDao
import com.tamtunnel.app.config.ConfigSerializer
import com.tamtunnel.app.database.entity.ServerEntity
import com.tamtunnel.app.database.entity.SubscriptionEntity
import com.tamtunnel.app.subscription.SubscriptionParser
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@javax.inject.Singleton
class SubscriptionRepository @Inject constructor(
    private val subscriptionDao: SubscriptionDao,
    private val serverDao: ServerDao,
    private val subscriptionParser: SubscriptionParser,
    private val configSerializer: ConfigSerializer
) {
    fun getAllSubscriptions(): Flow<List<SubscriptionEntity>> = subscriptionDao.getAllSubscriptions()

    suspend fun addSubscription(name: String, url: String, type: String = "base64"): Long {
        val entity = SubscriptionEntity(name = name, url = url, type = type)
        return subscriptionDao.insert(entity)
    }

    suspend fun updateSubscription(subscription: SubscriptionEntity) {
        subscriptionDao.update(subscription)
    }

    suspend fun deleteSubscription(id: Long) {
        serverDao.deleteBySubscription(id)
        subscriptionDao.deleteById(id)
    }

    suspend fun fetchAndUpdateSubscription(subscriptionId: Long): Result<List<ProxyConfig>> {
        return try {
            val subscription = subscriptionDao.getSubscriptionById(subscriptionId)
                ?: return Result.failure(IllegalArgumentException("Subscription not found"))
            val configs = subscriptionParser.fetchAndParse(subscription.url)
            serverDao.deleteBySubscription(subscriptionId)
            configs.forEach { config ->
                serverDao.insert(
                    ServerEntity(
                        name = config.remark ?: "${config.address}:${config.port}",
                        address = config.address,
                        port = config.port,
                        protocol = when (config) {
                            is com.tamtunnel.app.config.model.VLessConfig -> "vless"
                            is com.tamtunnel.app.config.model.VMessConfig -> "vmess"
                            is com.tamtunnel.app.config.model.TrojanConfig -> "trojan"
                            is com.tamtunnel.app.config.model.ShadowsocksConfig -> "shadowsocks"
                            else -> "unknown"
                        },
                        configJson = configSerializer.toJson(config),
                        subscriptionId = subscriptionId,
                        groupName = subscription.name
                    )
                )
            }
            subscriptionDao.update(subscription.copy(lastUpdate = System.currentTimeMillis()))
            Result.success(configs)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
