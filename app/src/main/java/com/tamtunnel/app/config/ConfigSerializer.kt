package com.tamtunnel.app.config

import com.google.gson.Gson
import com.google.gson.JsonObject
import com.tamtunnel.app.config.model.*

/**
 * Serializes and deserializes ProxyConfig to/from JSON for storage.
 * Uses type field for proper polymorphic deserialization.
 */
class ConfigSerializer(private val gson: Gson) {

    fun toJson(config: ProxyConfig): String {
        val obj = gson.toJsonTree(config).asJsonObject
        obj.addProperty("_type", when (config) {
            is VLessConfig -> "vless"
            is VMessConfig -> "vmess"
            is TrojanConfig -> "trojan"
            is ShadowsocksConfig -> "shadowsocks"
            else -> "unknown"
        })
        return gson.toJson(obj)
    }

    fun fromJson(json: String): ProxyConfig? {
        return try {
            val obj = gson.fromJson(json, JsonObject::class.java)
            val type = obj.get("_type")?.asString ?: obj.get("protocol")?.asString
                ?: inferType(obj)
            when (type) {
                "vless" -> gson.fromJson(json, VLessConfig::class.java)
                "vmess" -> gson.fromJson(json, VMessConfig::class.java)
                "trojan" -> gson.fromJson(json, TrojanConfig::class.java)
                "shadowsocks", "ss" -> gson.fromJson(json, ShadowsocksConfig::class.java)
                else -> null
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun inferType(obj: JsonObject): String? = when {
        obj.has("uuid") && obj.has("alterId") -> "vmess"
        obj.has("uuid") -> "vless"
        obj.has("password") && obj.has("method") -> "shadowsocks"
        obj.has("password") -> "trojan"
        else -> null
    }
}
