package com.tamtunnel.app.vpn

import android.content.Context
import android.content.Intent
import android.net.VpnService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VpnConnectionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun connect(
        configJson: String,
        bypassApps: List<String> = emptyList(),
        socksPort: Int = 10808,
        httpPort: Int = 10809,
        muxEnabled: Boolean = false,
        muxConcurrency: Int = 8,
        fragmentEnabled: Boolean = false,
        fragmentPackets: String = "tlshello",
        fragmentLength: String = "100-200",
        fragmentInterval: String = "10-20",
        localSharing: Boolean = false
    ) {
        val intent = Intent(context, TAMVpnService::class.java).apply {
            action = TAMVpnService.ACTION_CONNECT
            putExtra(TAMVpnService.EXTRA_CONFIG_JSON, configJson)
            putStringArrayListExtra(TAMVpnService.EXTRA_BYPASS_APPS, ArrayList(bypassApps))
            putExtra(TAMVpnService.EXTRA_SOCKS_PORT, socksPort)
            putExtra(TAMVpnService.EXTRA_HTTP_PORT, httpPort)
            putExtra(TAMVpnService.EXTRA_MUX_ENABLED, muxEnabled)
            putExtra(TAMVpnService.EXTRA_MUX_CONCURRENCY, muxConcurrency)
            putExtra(TAMVpnService.EXTRA_FRAGMENT_ENABLED, fragmentEnabled)
            putExtra(TAMVpnService.EXTRA_FRAGMENT_PACKETS, fragmentPackets)
            putExtra(TAMVpnService.EXTRA_FRAGMENT_LENGTH, fragmentLength)
            putExtra(TAMVpnService.EXTRA_FRAGMENT_INTERVAL, fragmentInterval)
            putExtra(TAMVpnService.EXTRA_LOCAL_SHARING, localSharing)
        }
        context.startService(intent)
    }

    fun disconnect() {
        context.startService(Intent(context, TAMVpnService::class.java).apply {
            action = TAMVpnService.ACTION_DISCONNECT
        })
    }

    fun prepareVpn(callback: (Boolean) -> Unit) {
        val intent = VpnService.prepare(context)
        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
            callback(false)
        } else {
            callback(true)
        }
    }
}
