package com.tamtunnel.app.xray

import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import com.tamtunnel.app.config.model.*

class XrayConfigGenerator(private val gson: Gson) {

    data class MuxSettings(
        val enabled: Boolean = false,
        val concurrency: Int = 8
    )

    data class FragmentSettings(
        val enabled: Boolean = false,
        val packets: String = "tlshello",
        val length: String = "100-200",
        val interval: String = "10-20"
    )

    data class RoutingRule(
        val type: RoutingRuleType,
        val value: String,
        val outbound: String
    )

    enum class RoutingRuleType { DOMAIN, GEOIP }

    fun generate(
        config: ProxyConfig,
        localSocksPort: Int = 10808,
        localHttpPort: Int = 10809,
        dnsServers: List<String> = listOf("1.1.1.1", "8.8.8.8"),
        routingRules: List<RoutingRule> = emptyList(),
        bypassApps: List<String> = emptyList(),
        muxSettings: MuxSettings = MuxSettings(),
        fragmentSettings: FragmentSettings = FragmentSettings(),
        enableLocalSharing: Boolean = false
    ): String {
        val outbound = when (config) {
            is VLessConfig -> createVLessOutbound(config)
            is VMessConfig -> createVMessOutbound(config)
            is TrojanConfig -> createTrojanOutbound(config)
            is ShadowsocksConfig -> createShadowsocksOutbound(config)
        }

        if (muxSettings.enabled) {
            outbound.add("mux", JsonObject().apply {
                addProperty("enabled", true)
                addProperty("concurrency", muxSettings.concurrency)
            })
        }

        if (fragmentSettings.enabled) {
            val stream = outbound.getAsJsonObject("streamSettings") ?: JsonObject()
            stream.add("sockopt", JsonObject().apply {
                addProperty("dialerProxy", "fragment")
                addProperty("tcpKeepAliveIdle", 100)
            })
            outbound.add("streamSettings", stream)
        }

        val inboundsArray = JsonArray().apply {
            add(createSocksInbound(localSocksPort, if (enableLocalSharing) "0.0.0.0" else "127.0.0.1"))
            add(createHttpInbound(localHttpPort, if (enableLocalSharing) "0.0.0.0" else "127.0.0.1"))
        }

        val outboundsArray = JsonArray().apply {
            add(outbound)
            add(createDirectOutbound())
            add(createBlockOutbound())
        }

        if (fragmentSettings.enabled) {
            outboundsArray.add(createFragmentOutbound(fragmentSettings))
        }

        return gson.toJson(JsonObject().apply {
            add("log", JsonObject().apply { addProperty("loglevel", "warning") })
            add("inbounds", inboundsArray)
            add("outbounds", outboundsArray)
            add("routing", createRouting(routingRules))
            add("dns", createDns(dnsServers))
        })
    }

    private fun createVLessOutbound(config: VLessConfig): JsonObject {
        val streamSettings = buildStreamSettings(
            network = config.network,
            security = config.security,
            sni = config.sni ?: config.address,
            fingerprint = config.fingerprint,
            publicKey = config.publicKey,
            shortId = config.shortId,
            spiderX = config.spiderX,
            alpn = config.alpn,
            path = config.path,
            host = config.host,
            serviceName = config.serviceName,
            mode = config.mode
        )

        return JsonObject().apply {
            addProperty("protocol", "vless")
            addProperty("tag", "proxy")
            add("settings", JsonObject().apply {
                add("vnext", JsonArray().apply {
                    add(JsonObject().apply {
                        addProperty("address", config.address)
                        addProperty("port", config.port)
                        add("users", JsonArray().apply {
                            add(JsonObject().apply {
                                addProperty("id", config.uuid)
                                addProperty("encryption", config.encryption)
                                config.flow?.let { addProperty("flow", it) }
                            })
                        })
                    })
                })
            })
            add("streamSettings", streamSettings)
        }
    }

    private fun createVMessOutbound(config: VMessConfig): JsonObject {
        val streamSettings = buildStreamSettings(
            network = config.network,
            security = config.tls ?: "none",
            sni = config.sni ?: config.address,
            alpn = config.alpn,
            path = config.path,
            host = config.host
        )

        return JsonObject().apply {
            addProperty("protocol", "vmess")
            addProperty("tag", "proxy")
            add("settings", JsonObject().apply {
                add("vnext", JsonArray().apply {
                    add(JsonObject().apply {
                        addProperty("address", config.address)
                        addProperty("port", config.port)
                        add("users", JsonArray().apply {
                            add(JsonObject().apply {
                                addProperty("id", config.uuid)
                                addProperty("alterId", config.alterId)
                                addProperty("security", config.security)
                            })
                        })
                    })
                })
            })
            add("streamSettings", streamSettings)
        }
    }

    private fun createTrojanOutbound(config: TrojanConfig): JsonObject {
        val security = when {
            config.publicKey != null -> "reality"
            config.sni != null -> "tls"
            else -> "none"
        }
        val streamSettings = buildStreamSettings(
            network = config.network,
            security = security,
            sni = config.sni ?: config.address,
            fingerprint = config.fingerprint,
            publicKey = config.publicKey,
            shortId = config.shortId,
            alpn = config.alpn,
            path = config.path,
            host = config.host,
            serviceName = config.serviceName
        )

        return JsonObject().apply {
            addProperty("protocol", "trojan")
            addProperty("tag", "proxy")
            add("settings", JsonObject().apply {
                add("servers", JsonArray().apply {
                    add(JsonObject().apply {
                        addProperty("address", config.address)
                        addProperty("port", config.port)
                        addProperty("password", config.password)
                    })
                })
            })
            add("streamSettings", streamSettings)
        }
    }

    private fun createShadowsocksOutbound(config: ShadowsocksConfig): JsonObject {
        return JsonObject().apply {
            addProperty("protocol", "shadowsocks")
            addProperty("tag", "proxy")
            add("settings", JsonObject().apply {
                add("servers", JsonArray().apply {
                    add(JsonObject().apply {
                        addProperty("address", config.address)
                        addProperty("port", config.port)
                        addProperty("password", config.password)
                        addProperty("method", config.method)
                    })
                })
            })
        }
    }

    private fun buildStreamSettings(
        network: String,
        security: String = "none",
        sni: String? = null,
        fingerprint: String? = null,
        publicKey: String? = null,
        shortId: String? = null,
        spiderX: String? = null,
        alpn: String? = null,
        path: String? = null,
        host: String? = null,
        serviceName: String? = null,
        mode: String? = null
    ): JsonObject {
        return JsonObject().apply {
            addProperty("network", network)
            addProperty("security", security)

            when (security) {
                "reality" -> add("realitySettings", JsonObject().apply {
                    addProperty("serverName", sni ?: "")
                    addProperty("fingerprint", fingerprint ?: "chrome")
                    addProperty("publicKey", publicKey ?: "")
                    addProperty("shortId", shortId ?: "")
                    spiderX?.let { addProperty("spiderX", it) }
                })
                "tls" -> add("tlsSettings", JsonObject().apply {
                    addProperty("serverName", sni ?: "")
                    fingerprint?.let { addProperty("fingerprint", it) }
                    alpn?.let {
                        add("alpn", JsonArray().apply { it.split(",").forEach { a -> add(a.trim()) } })
                    }
                })
            }

            when (network) {
                "ws", "websocket" -> add("wsSettings", JsonObject().apply {
                    addProperty("path", path ?: "/")
                    host?.let {
                        add("headers", JsonObject().apply { addProperty("Host", it) })
                    }
                })
                "grpc" -> add("grpcSettings", JsonObject().apply {
                    addProperty("serviceName", serviceName ?: "")
                    addProperty("multiMode", mode == "multi")
                })
                "h2", "http" -> add("httpSettings", JsonObject().apply {
                    addProperty("path", path ?: "/")
                    host?.let { add("host", JsonArray().apply { add(it) }) }
                })
                "tcp" -> {
                    if (host != null || path != null) {
                        add("tcpSettings", JsonObject().apply {
                            add("header", JsonObject().apply {
                                addProperty("type", "http")
                                add("request", JsonObject().apply {
                                    path?.let { addProperty("path", it) }
                                    host?.let {
                                        add("headers", JsonObject().apply {
                                            add("Host", JsonArray().apply { add(it) })
                                        })
                                    }
                                })
                            })
                        })
                    }
                }
            }
        }
    }

    private fun createSocksInbound(port: Int, listen: String): JsonObject {
        return JsonObject().apply {
            addProperty("tag", "socks-in")
            addProperty("listen", listen)
            addProperty("port", port)
            addProperty("protocol", "socks")
            add("settings", JsonObject().apply {
                addProperty("udp", true)
                addProperty("auth", "noauth")
            })
            add("sniffing", JsonObject().apply {
                addProperty("enabled", true)
                add("destOverride", JsonArray().apply { add("http"); add("tls") })
            })
        }
    }

    private fun createHttpInbound(port: Int, listen: String): JsonObject {
        return JsonObject().apply {
            addProperty("tag", "http-in")
            addProperty("listen", listen)
            addProperty("port", port)
            addProperty("protocol", "http")
        }
    }

    private fun createDirectOutbound() = JsonObject().apply {
        addProperty("protocol", "freedom")
        addProperty("tag", "direct")
    }

    private fun createBlockOutbound() = JsonObject().apply {
        addProperty("protocol", "blackhole")
        addProperty("tag", "block")
    }

    private fun createFragmentOutbound(settings: FragmentSettings) = JsonObject().apply {
        addProperty("tag", "fragment")
        addProperty("protocol", "freedom")
        add("settings", JsonObject().apply {
            addProperty("fragment", true)
            add("fragmentSettings", JsonObject().apply {
                addProperty("packets", settings.packets)
                addProperty("length", settings.length)
                addProperty("interval", settings.interval)
            })
        })
        add("streamSettings", JsonObject().apply {
            add("sockopt", JsonObject().apply {
                addProperty("tcpNoDelay", true)
            })
        })
    }

    private fun createRouting(rules: List<RoutingRule>): JsonObject {
        val rulesArray = JsonArray()
        rules.forEach { rule ->
            rulesArray.add(JsonObject().apply {
                addProperty("type", "field")
                when (rule.type) {
                    RoutingRuleType.DOMAIN -> add("domain", JsonArray().apply { add(rule.value) })
                    RoutingRuleType.GEOIP -> add("ip", JsonArray().apply { add(rule.value) })
                }
                addProperty("outboundTag", rule.outbound)
            })
        }
        rulesArray.add(JsonObject().apply {
            addProperty("type", "field")
            add("ip", JsonArray().apply { add("geoip:private") })
            addProperty("outboundTag", "direct")
        })

        return JsonObject().apply {
            addProperty("domainStrategy", "IPIfNonMatch")
            add("rules", rulesArray)
        }
    }

    private fun createDns(servers: List<String>): JsonObject {
        val arr = JsonArray()
        servers.forEach { arr.add(it) }
        return JsonObject().apply { add("servers", arr) }
    }
}
