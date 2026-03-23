package com.tamtunnel.app.subscription

import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import com.tamtunnel.app.config.ConfigParser
import com.tamtunnel.app.config.model.ProxyConfig
import java.net.URL
import java.util.Base64

class SubscriptionParser(
    private val configParser: ConfigParser,
    private val gson: Gson
) {

    sealed class SubscriptionFormat {
        object Base64 : SubscriptionFormat()
        object Json : SubscriptionFormat()
        object Clash : SubscriptionFormat()
        object SingBox : SubscriptionFormat()
    }

    fun detectFormat(content: String): SubscriptionFormat {
        val trimmed = content.trim()
        return when {
            trimmed.startsWith("{") && trimmed.contains("proxies") -> SubscriptionFormat.Clash
            trimmed.startsWith("{") && trimmed.contains("outbounds") -> SubscriptionFormat.SingBox
            trimmed.startsWith("[") || trimmed.startsWith("{") -> SubscriptionFormat.Json
            else -> SubscriptionFormat.Base64
        }
    }

    fun parse(content: String, format: SubscriptionFormat? = null): List<ProxyConfig> {
        val fmt = format ?: detectFormat(content)
        return when (fmt) {
            SubscriptionFormat.Base64 -> parseBase64(content)
            SubscriptionFormat.Json -> parseJson(content)
            SubscriptionFormat.Clash -> parseClash(content)
            SubscriptionFormat.SingBox -> parseSingBox(content)
        }
    }

    fun fetchAndParse(url: String): List<ProxyConfig> {
        return try {
            val connection = URL(url).openConnection()
            connection.connectTimeout = 15000
            connection.readTimeout = 15000
            val content = connection.getInputStream().bufferedReader().readText()
            parse(content)
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun parseBase64(content: String): List<ProxyConfig> {
        return try {
            val cleaned = content.trim().replace(" ", "").replace("\n", "")
            val decoded = String(decodeBase64Flexible(cleaned))
            decoded.lines()
                .mapNotNull { line ->
                    val trimmed = line.trim()
                    if (trimmed.isNotEmpty()) configParser.parse(trimmed) else null
                }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun parseJson(content: String): List<ProxyConfig> {
        return try {
            val json = gson.fromJson(content.trim(), JsonArray::class.java)
            json?.mapNotNull { element ->
                configParser.parse(element.toString())
            } ?: emptyList()
        } catch (e: Exception) {
            try {
                val obj = gson.fromJson(content.trim(), JsonObject::class.java)
                val arr = obj.getAsJsonArray("servers") ?: obj.getAsJsonArray("proxies")
                arr?.mapNotNull { element ->
                    configParser.parse(element.toString())
                } ?: emptyList()
            } catch (e2: Exception) {
                emptyList()
            }
        }
    }

    private fun parseClash(content: String): List<ProxyConfig> {
        return try {
            val obj = gson.fromJson(content, JsonObject::class.java)
            val proxies = obj.getAsJsonArray("proxies") ?: return emptyList()
            proxies.mapNotNull { element ->
                val proxy = element.asJsonObject
                val type = proxy.get("type")?.asString ?: return@mapNotNull null
                when (type.lowercase()) {
                    "vmess" -> parseClashVMess(proxy)
                    "vless" -> parseClashVLess(proxy)
                    "trojan" -> parseClashTrojan(proxy)
                    "ss", "shadowsocks" -> parseClashSS(proxy)
                    else -> null
                }
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun parseClashVMess(proxy: JsonObject): ProxyConfig? {
        val uuid = proxy.get("uuid")?.asString ?: return null
        val server = proxy.get("server")?.asString ?: return null
        val port = proxy.get("port")?.asInt ?: return null
        val map = mutableMapOf<String, Any?>(
            "v" to "2",
            "ps" to proxy.get("name")?.asString,
            "add" to server,
            "port" to port,
            "id" to uuid,
            "aid" to (proxy.get("alterId")?.asInt ?: 0),
            "net" to (proxy.get("network")?.asString ?: "tcp"),
            "type" to (proxy.get("type")?.asString ?: "none"),
            "host" to (proxy.get("servername")?.asString ?: proxy.get("host")?.asString),
            "path" to proxy.get("path")?.asString,
            "tls" to (proxy.get("tls")?.asString ?: "none"),
            "sni" to (proxy.get("servername")?.asString ?: proxy.get("sni")?.asString),
            "alpn" to proxy.get("alpn")?.asString
        )
        val json = gson.toJson(map.filterValues { it != null })
        val encoded = Base64.getUrlEncoder().withoutPadding().encodeToString(json.toByteArray())
        return configParser.parse("vmess://$encoded")
    }

    private fun parseClashVLess(proxy: JsonObject): ProxyConfig? {
        val uuid = proxy.get("uuid")?.asString ?: return null
        val server = proxy.get("server")?.asString ?: return null
        val port = proxy.get("port")?.asInt ?: 443
        val params = mutableListOf<String>()
        proxy.get("network")?.asString?.let { params.add("type=$it") }
        proxy.get("security")?.asString?.takeIf { it != "none" }?.let { params.add("security=$it") }
        proxy.get("servername")?.asString?.let { params.add("sni=$it") }
        proxy.get("flow")?.asString?.let { params.add("flow=$it") }
        proxy.get("path")?.asString?.let { params.add("path=${java.net.URLEncoder.encode(it, "UTF-8")}") }
        proxy.get("host")?.asString?.let { params.add("host=$it") }
        val name = proxy.get("name")?.asString?.let { "#${java.net.URLEncoder.encode(it, "UTF-8")}" } ?: ""
        return configParser.parse("vless://$uuid@$server:$port?${params.joinToString("&")}$name")
    }

    private fun parseClashTrojan(proxy: JsonObject): ProxyConfig? {
        val password = proxy.get("password")?.asString ?: return null
        val server = proxy.get("server")?.asString ?: return null
        val port = proxy.get("port")?.asInt ?: 443
        val params = mutableListOf<String>()
        proxy.get("network")?.asString?.let { params.add("type=$it") }
        proxy.get("servername")?.asString?.let { params.add("sni=$it") }
        proxy.get("path")?.asString?.let { params.add("path=${java.net.URLEncoder.encode(it, "UTF-8")}") }
        proxy.get("host")?.asString?.let { params.add("host=$it") }
        val name = proxy.get("name")?.asString?.let { "#${java.net.URLEncoder.encode(it, "UTF-8")}" } ?: ""
        return configParser.parse("trojan://$password@$server:$port?${params.joinToString("&")}$name")
    }

    private fun parseClashSS(proxy: JsonObject): ProxyConfig? {
        val cipher = proxy.get("cipher")?.asString ?: "aes-256-gcm"
        val password = proxy.get("password")?.asString ?: return null
        val server = proxy.get("server")?.asString ?: return null
        val port = proxy.get("port")?.asInt ?: 8388
        val name = proxy.get("name")?.asString?.let { "#${java.net.URLEncoder.encode(it, "UTF-8")}" } ?: ""
        val userInfo = Base64.getUrlEncoder().withoutPadding().encodeToString("$cipher:$password".toByteArray())
        return configParser.parse("ss://$userInfo@$server:$port$name")
    }

    private fun parseSingBox(content: String): List<ProxyConfig> {
        return try {
            val obj = gson.fromJson(content, JsonObject::class.java)
            val outbounds = obj.getAsJsonArray("outbounds") ?: return emptyList()
            outbounds.mapNotNull { element ->
                val out = element.asJsonObject
                val type = out.get("type")?.asString ?: return@mapNotNull null
                when (type.lowercase()) {
                    "vless", "vmess", "trojan", "shadowsocks" -> {
                        val tag = out.get("tag")?.asString
                        val settings = out.getAsJsonObject("settings") ?: return@mapNotNull null
                        val server = settings.get("address")?.asString ?: settings.get("server")?.asString ?: return@mapNotNull null
                        val port = settings.get("port")?.asInt ?: settings.get("server_port")?.asInt ?: return@mapNotNull null
                        configParser.parse(gson.toJson(mapOf(
                            "protocol" to type,
                            "name" to tag,
                            "address" to server,
                            "port" to port,
                            "settings" to settings
                        )))
                    }
                    else -> null
                }
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun decodeBase64Flexible(value: String): ByteArray {
        return runCatching { Base64.getUrlDecoder().decode(value) }
            .recoverCatching { Base64.getDecoder().decode(value) }
            .recoverCatching { Base64.getUrlDecoder().decode(padBase64(value)) }
            .getOrElse { Base64.getDecoder().decode(padBase64(value)) }
    }

    private fun padBase64(value: String): String {
        val mod = value.length % 4
        return if (mod == 0) value else value + "=".repeat(4 - mod)
    }
}
