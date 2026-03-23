package com.tamtunnel.app.config

import com.google.gson.Gson
import com.google.common.truth.Truth.assertThat
import com.tamtunnel.app.config.model.ShadowsocksConfig
import com.tamtunnel.app.config.model.VLessConfig
import com.tamtunnel.app.config.model.VMessConfig
import org.junit.Test
import java.util.Base64

class ConfigParserTest {

    private val parser = ConfigParser(Gson())

    @Test
    fun `parse vless link`() {
        val link = "vless://11111111-1111-1111-1111-111111111111@example.com:443?type=ws&security=tls&sni=example.com#Test"
        val config = parser.parse(link)
        assertThat(config).isInstanceOf(VLessConfig::class.java)
        val vless = config as VLessConfig
        assertThat(vless.address).isEqualTo("example.com")
        assertThat(vless.port).isEqualTo(443)
        assertThat(vless.network).isEqualTo("ws")
    }

    @Test
    fun `parse vmess link`() {
        val json = """{"v":"2","ps":"Node","add":"example.com","port":443,"id":"11111111-1111-1111-1111-111111111111","aid":0,"net":"tcp","type":"none","host":"","path":"","tls":"tls"}"""
        val encoded = Base64.getUrlEncoder().withoutPadding().encodeToString(json.toByteArray())
        val config = parser.parse("vmess://$encoded")
        assertThat(config).isInstanceOf(VMessConfig::class.java)
        val vmess = config as VMessConfig
        assertThat(vmess.address).isEqualTo("example.com")
        assertThat(vmess.port).isEqualTo(443)
    }

    @Test
    fun `parse shadowsocks link`() {
        val userInfo = Base64.getUrlEncoder().withoutPadding()
            .encodeToString("aes-256-gcm:password123".toByteArray())
        val config = parser.parse("ss://$userInfo@1.1.1.1:8388#node")
        assertThat(config).isInstanceOf(ShadowsocksConfig::class.java)
        val ss = config as ShadowsocksConfig
        assertThat(ss.address).isEqualTo("1.1.1.1")
        assertThat(ss.port).isEqualTo(8388)
    }

    @Test
    fun `invalid link returns null`() {
        val config = parser.parse("not-a-valid-link")
        assertThat(config).isNull()
    }
}
