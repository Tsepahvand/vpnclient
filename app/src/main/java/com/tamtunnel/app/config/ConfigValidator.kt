package com.tamtunnel.app.config

import com.tamtunnel.app.config.model.ProxyConfig

object ConfigValidator {
    fun isValid(config: ProxyConfig?): Boolean {
        if (config == null) return false
        if (config.address.isBlank()) return false
        if (config.port !in 1..65535) return false
        return true
    }
}
