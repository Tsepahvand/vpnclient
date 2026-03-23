package com.tamtunnel.app.subscription

import com.google.gson.Gson
import com.google.common.truth.Truth.assertThat
import com.tamtunnel.app.config.ConfigParser
import org.junit.Test
import java.util.Base64

class SubscriptionParserTest {

    private val parser = SubscriptionParser(
        configParser = ConfigParser(Gson()),
        gson = Gson()
    )

    @Test
    fun `detects base64 format`() {
        val content = Base64.getEncoder().encodeToString("vless://id@host:443?type=tcp#n".toByteArray())
        val format = parser.detectFormat(content)
        assertThat(format).isInstanceOf(SubscriptionParser.SubscriptionFormat.Base64::class.java)
    }

    @Test
    fun `parse base64 subscription`() {
        val raw = """
            vless://11111111-1111-1111-1111-111111111111@example.com:443?type=tcp#n1
            trojan://pass@example.org:443?type=tcp#n2
        """.trimIndent()
        val b64 = Base64.getEncoder().encodeToString(raw.toByteArray())
        val configs = parser.parse(b64)
        assertThat(configs).hasSize(2)
    }
}
