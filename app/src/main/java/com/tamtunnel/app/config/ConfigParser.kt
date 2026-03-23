package com.tamtunnel.app.config

import com.google.gson.Gson
import com.google.gson.JsonObject
import com.tamtunnel.app.config.model.*
import java.net.URLDecoder
import java.util.Base64

class ConfigParser(private val gson: Gson) {

    fun parse(link: String): ProxyConfig? {
        val trimmed = link.trim()
        return when {
            trimmed.startsWith("vless://") -> parseVLess(trimmed)
            trimmed.startsWith("vmess://") -> parseVMess(trimmed)
            trimmed.startsWith("trojan://") -> parseTrojan(trimmed)
            trimmed.startsWith("ss://") -> parseShadowsocks(trimmed)
            else -> tryParseJson(trimmed)
        }
    }

    private fun parseVLess(link: String): VLessConfig? {
        return try {
            val uri = java.net.URI(link)
            val uuid = uri.userInfo ?: return null
            val host = uri.host ?: return null
            val port = uri.port.takeIf { it > 0 } ?: 443
            val params = parseParams(uri.rawQuery ?: "")
            val fragment = uri.fragment?.let { URLDecoder.decode(it, "UTF-8") }

            VLessConfig(
                address = host,
                port = port,
                uuid = uuid,
                flow = params["flow"],
                encryption = params["encryption"] ?: "none",
                remark = fragment,
                network = params["type"] ?: params["network"] ?: "tcp",
                security = params["security"] ?: "none",
                sni = params["sni"] ?: params["host"],
                fingerprint = params["fp"],
                publicKey = params["pbk"],
                shortId = params["sid"],
                spiderX = params["spx"],
                spiderY = params["spy"],
                alpn = params["alpn"],
                path = params["path"],
                host = params["host"],
                type = params["headerType"],
                serviceName = params["serviceName"],
                mode = params["mode"]
            )
        } catch (e: Exception) {
            null
        }
    }

    private fun parseVMess(link: String): VMessConfig? {
        return try {
            val base64 = link.removePrefix("vmess://").trim()
            val json = String(decodeBase64Flexible(base64))
            val obj = gson.fromJson(json, JsonObject::class.java)

            VMessConfig(
                address = obj.get("add")?.asString ?: return null,
                port = obj.get("port")?.asInt ?: return null,
                uuid = obj.get("id")?.asString ?: return null,
                alterId = obj.get("aid")?.asInt ?: 0,
                security = obj.get("security")?.asString ?: "auto",
                remark = obj.get("ps")?.asString,
                network = obj.get("net")?.asString ?: "tcp",
                sni = obj.get("sni")?.asString ?: obj.get("host")?.asString,
                host = obj.get("host")?.asString,
                path = obj.get("path")?.asString,
                type = obj.get("type")?.asString,
                tls = obj.get("tls")?.asString,
                alpn = obj.get("alpn")?.asString
            )
        } catch (e: Exception) {
            null
        }
    }

    private fun parseTrojan(link: String): TrojanConfig? {
        return try {
            val uri = java.net.URI(link)
            val password = uri.userInfo ?: return null
            val host = uri.host ?: return null
            val port = uri.port.takeIf { it > 0 } ?: 443
            val params = parseParams(uri.rawQuery ?: "")
            val fragment = uri.fragment?.let { URLDecoder.decode(it, "UTF-8") }

            TrojanConfig(
                address = host,
                port = port,
                password = password,
                remark = fragment,
                network = params["type"] ?: params["network"] ?: "tcp",
                sni = params["sni"] ?: params["host"],
                fingerprint = params["fp"],
                publicKey = params["pbk"],
                shortId = params["sid"],
                spiderX = params["spx"],
                spiderY = params["spy"],
                alpn = params["alpn"],
                path = params["path"],
                host = params["host"],
                type = params["headerType"],
                serviceName = params["serviceName"],
                mode = params["mode"]
            )
        } catch (e: Exception) {
            null
        }
    }

    private fun parseShadowsocks(link: String): ShadowsocksConfig? {
        return try {
            val rest = link.removePrefix("ss://")
            val atIndex = rest.lastIndexOf('@')
            if (atIndex < 0) return null

            val userInfo = rest.substring(0, atIndex)
            val hostPort = rest.substring(atIndex + 1)
            val hashIndex = hostPort.indexOf('#')
            val (host, portStr) = if (hashIndex >= 0) {
                val hp = hostPort.substring(0, hashIndex)
                val fragment = hostPort.substring(hashIndex + 1)
                val parts = hp.split(':')
                Pair(parts.getOrNull(0) ?: "", parts.getOrNull(1) ?: "8388")
            } else {
                val parts = hostPort.split(':')
                Pair(parts.getOrNull(0) ?: "", parts.getOrNull(1) ?: "8388")
            }

            val decodedUser = String(decodeBase64Flexible(userInfo))
            val methodPassword = decodedUser.split(':')
            val method = methodPassword.getOrNull(0) ?: "aes-256-gcm"
            val password = methodPassword.getOrNull(1) ?: return null

            val remark = if (hashIndex >= 0) URLDecoder.decode(hostPort.substring(hashIndex + 1), "UTF-8") else null

            ShadowsocksConfig(
                address = host,
                port = portStr.toIntOrNull() ?: 8388,
                password = password,
                method = method,
                remark = remark
            )
        } catch (e: Exception) {
            null
        }
    }

    private fun tryParseJson(json: String): ProxyConfig? {
        return try {
            val obj = gson.fromJson(json, JsonObject::class.java)
            when (obj.get("protocol")?.asString ?: obj.get("type")?.asString) {
                "vless" -> parseVLessFromJson(obj)
                "vmess" -> parseVMessFromJson(obj)
                "trojan" -> parseTrojanFromJson(obj)
                "shadowsocks", "ss" -> parseShadowsocksFromJson(obj)
                else -> null
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun parseVLessFromJson(obj: JsonObject): VLessConfig? {
        val settings = obj.getAsJsonObject("settings")?.getAsJsonArray("vnext")?.get(0)?.asJsonObject
            ?: obj.getAsJsonObject("settings") ?: obj
        val address = settings.get("address")?.asString ?: obj.get("add")?.asString ?: return null
        val port = settings.get("port")?.asInt ?: obj.get("port")?.asInt ?: 443
        val users = settings.getAsJsonArray("users")?.get(0)?.asJsonObject
        val uuid = users?.get("id")?.asString ?: obj.get("id")?.asString ?: return null
        val streamSettings = obj.getAsJsonObject("streamSettings") ?: obj.getAsJsonObject("stream")
        return VLessConfig(
            address = address,
            port = port,
            uuid = uuid,
            remark = obj.get("name")?.asString ?: obj.get("ps")?.asString,
            network = streamSettings?.get("network")?.asString ?: "tcp",
            sni = streamSettings?.getAsJsonObject("realitySettings")?.get("serverNames")?.asString
                ?: streamSettings?.getAsJsonObject("tlsSettings")?.getAsJsonArray("serverNames")?.get(0)?.asString
        )
    }

    private fun parseVMessFromJson(obj: JsonObject): VMessConfig? {
        val settings = obj.getAsJsonObject("settings")?.getAsJsonArray("vnext")?.get(0)?.asJsonObject
            ?: obj
        val users = settings.getAsJsonArray("users")?.get(0)?.asJsonObject
        return VMessConfig(
            address = settings.get("address")?.asString ?: obj.get("add")?.asString ?: return null,
            port = settings.get("port")?.asInt ?: obj.get("port")?.asInt ?: return null,
            uuid = users?.get("id")?.asString ?: obj.get("id")?.asString ?: return null,
            remark = obj.get("name")?.asString ?: obj.get("ps")?.asString
        )
    }

    private fun parseTrojanFromJson(obj: JsonObject): TrojanConfig? {
        val settings = obj.getAsJsonObject("settings")?.getAsJsonArray("servers")?.get(0)?.asJsonObject
            ?: obj
        return TrojanConfig(
            address = settings.get("address")?.asString ?: obj.get("address")?.asString ?: return null,
            port = settings.get("port")?.asInt ?: obj.get("port")?.asInt ?: return null,
            password = settings.get("password")?.asString ?: obj.get("password")?.asString ?: return null,
            remark = obj.get("name")?.asString ?: obj.get("ps")?.asString
        )
    }

    private fun parseShadowsocksFromJson(obj: JsonObject): ShadowsocksConfig? {
        val settings = obj.getAsJsonObject("settings")?.getAsJsonArray("servers")?.get(0)?.asJsonObject
            ?: obj
        return ShadowsocksConfig(
            address = settings.get("address")?.asString ?: obj.get("server")?.asString ?: return null,
            port = settings.get("port")?.asInt ?: obj.get("server_port")?.asInt ?: return null,
            password = settings.get("password")?.asString ?: obj.get("password")?.asString ?: return null,
            method = settings.get("method")?.asString ?: obj.get("method")?.asString ?: "aes-256-gcm",
            remark = obj.get("name")?.asString ?: obj.get("ps")?.asString
        )
    }

    private fun parseParams(query: String): Map<String, String> {
        if (query.isEmpty()) return emptyMap()
        return query.split('&').mapNotNull { param ->
            val eq = param.indexOf('=')
            if (eq > 0) {
                val key = URLDecoder.decode(param.substring(0, eq), "UTF-8")
                val value = URLDecoder.decode(param.substring(eq + 1), "UTF-8")
                key to value
            } else null
        }.toMap()
    }

    private fun decodeBase64Flexible(value: String): ByteArray {
        val normalized = value.trim().replace(" ", "")
        return runCatching { Base64.getUrlDecoder().decode(normalized) }
            .recoverCatching { Base64.getDecoder().decode(normalized) }
            .recoverCatching { Base64.getUrlDecoder().decode(padBase64(normalized)) }
            .getOrElse { Base64.getDecoder().decode(padBase64(normalized)) }
    }

    private fun padBase64(value: String): String {
        val mod = value.length % 4
        return if (mod == 0) value else value + "=".repeat(4 - mod)
    }
}
