package com.tamtunnel.app.vpn

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.net.TrafficStats
import android.net.VpnService
import android.os.Build
import android.os.ParcelFileDescriptor
import androidx.core.app.NotificationCompat
import engine.Engine
import engine.Key
import com.tamtunnel.app.config.ConfigSerializer
import com.tamtunnel.app.config.model.ProxyConfig
import com.tamtunnel.app.ui.MainActivity
import com.tamtunnel.app.utils.LogBuffer
import com.tamtunnel.app.utils.PreferencesManager
import com.tamtunnel.app.utils.TrafficMonitor
import com.tamtunnel.app.xray.XrayConfigGenerator
import com.tamtunnel.app.xray.XrayProcessManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import javax.inject.Inject

@AndroidEntryPoint
class TAMVpnService : VpnService() {

    @Inject lateinit var xrayConfigGenerator: XrayConfigGenerator
    @Inject lateinit var xrayProcessManager: XrayProcessManager
    @Inject lateinit var configSerializer: ConfigSerializer
    @Inject lateinit var logBuffer: LogBuffer
    @Inject lateinit var preferencesManager: PreferencesManager

    private var vpnInterface: ParcelFileDescriptor? = null
    private var tun2SocksJob: Job? = null
    private var trafficMonitorJob: Job? = null
    private val serviceScope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    companion object {
        private const val CHANNEL_ID = "tam_tunnel_vpn"
        private const val NOTIFICATION_ID = 1
        private const val VPN_MTU = 1500

        const val ACTION_CONNECT = "com.tamtunnel.app.CONNECT"
        const val ACTION_DISCONNECT = "com.tamtunnel.app.DISCONNECT"
        const val EXTRA_CONFIG_JSON = "config_json"
        const val EXTRA_BYPASS_APPS = "bypass_apps"
        const val EXTRA_SOCKS_PORT = "socks_port"
        const val EXTRA_HTTP_PORT = "http_port"
        const val EXTRA_MUX_ENABLED = "mux_enabled"
        const val EXTRA_MUX_CONCURRENCY = "mux_concurrency"
        const val EXTRA_FRAGMENT_ENABLED = "fragment_enabled"
        const val EXTRA_FRAGMENT_PACKETS = "fragment_packets"
        const val EXTRA_FRAGMENT_LENGTH = "fragment_length"
        const val EXTRA_FRAGMENT_INTERVAL = "fragment_interval"
        const val EXTRA_LOCAL_SHARING = "local_sharing"
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_CONNECT -> {
                val configJson = intent.getStringExtra(EXTRA_CONFIG_JSON)
                val bypassApps = intent.getStringArrayListExtra(EXTRA_BYPASS_APPS) ?: emptyList()
                val socksPort = intent.getIntExtra(EXTRA_SOCKS_PORT, 10808)
                val httpPort = intent.getIntExtra(EXTRA_HTTP_PORT, 10809)
                val muxEnabled = intent.getBooleanExtra(EXTRA_MUX_ENABLED, false)
                val muxConcurrency = intent.getIntExtra(EXTRA_MUX_CONCURRENCY, 8)
                val fragmentEnabled = intent.getBooleanExtra(EXTRA_FRAGMENT_ENABLED, false)
                val fragmentPackets = intent.getStringExtra(EXTRA_FRAGMENT_PACKETS) ?: "tlshello"
                val fragmentLength = intent.getStringExtra(EXTRA_FRAGMENT_LENGTH) ?: "100-200"
                val fragmentInterval = intent.getStringExtra(EXTRA_FRAGMENT_INTERVAL) ?: "10-20"
                val localSharing = intent.getBooleanExtra(EXTRA_LOCAL_SHARING, false)

                if (configJson != null) {
                    serviceScope.launch {
                        connect(
                            configJson, bypassApps, socksPort, httpPort,
                            muxEnabled, muxConcurrency,
                            fragmentEnabled, fragmentPackets, fragmentLength, fragmentInterval,
                            localSharing
                        )
                    }
                }
            }
            ACTION_DISCONNECT -> {
                disconnect()
            }
        }
        return START_STICKY
    }

    private suspend fun connect(
        configJson: String, bypassApps: List<String>,
        socksPort: Int, httpPort: Int,
        muxEnabled: Boolean, muxConcurrency: Int,
        fragmentEnabled: Boolean, fragmentPackets: String,
        fragmentLength: String, fragmentInterval: String,
        localSharing: Boolean
    ) {
        withContext(Dispatchers.IO) {
            try {
                startForeground(NOTIFICATION_ID, createNotification("Connecting..."))
                logBuffer.append("[INFO] Connecting to VPN...")

                val config = configSerializer.fromJson(configJson)
                if (config == null) {
                    logBuffer.append("[ERROR] Invalid configuration JSON")
                    broadcastState(VpnState.FAILED, "Invalid config")
                    return@withContext
                }

                val xrayConfig = xrayConfigGenerator.generate(
                    config = config,
                    localSocksPort = socksPort,
                    localHttpPort = httpPort,
                    muxSettings = XrayConfigGenerator.MuxSettings(muxEnabled, muxConcurrency),
                    fragmentSettings = XrayConfigGenerator.FragmentSettings(
                        fragmentEnabled, fragmentPackets, fragmentLength, fragmentInterval
                    ),
                    enableLocalSharing = localSharing
                )

                val result = xrayProcessManager.start(xrayConfig)
                if (result.isFailure) {
                    broadcastState(VpnState.FAILED, result.exceptionOrNull()?.message ?: "Xray failed")
                    stopForeground(STOP_FOREGROUND_REMOVE)
                    return@withContext
                }

                establishVpn(config.remark ?: config.address, bypassApps)
                runCatching { preferencesManager.resetTraffic() }
                runCatching { preferencesManager.resetCurrentSpeed() }
                TrafficMonitor.resetAll()
                startTun2Socks(socksPort)
                startTrafficMonitoring()
                broadcastState(VpnState.CONNECTED, null)
                updateNotification("Connected - ${config.remark ?: config.address}")
                logBuffer.append("[INFO] VPN connected: ${config.remark ?: config.address}")

            } catch (e: Exception) {
                logBuffer.append("[ERROR] Connection failed: ${e.message}")
                broadcastState(VpnState.FAILED, e.message)
                stopForeground(STOP_FOREGROUND_REMOVE)
            }
        }
    }

    private fun establishVpn(serverName: String, bypassApps: List<String>) {
        val builder = Builder()
            .setSession(serverName)
            .setMtu(VPN_MTU)
            .addAddress("10.0.0.2", 32)
            .addRoute("0.0.0.0", 0)
            .addDnsServer("1.1.1.1")
            .addDnsServer("8.8.8.8")
            .setBlocking(false)

        try { builder.addDisallowedApplication(packageName) } catch (_: Exception) {}

        bypassApps.forEach { pkg ->
            try { builder.addDisallowedApplication(pkg) } catch (_: Exception) {}
        }

        vpnInterface = builder.establish()
        checkNotNull(vpnInterface) { "Failed to establish VPN interface" }
    }

    private fun startTun2Socks(socksPort: Int) {
        val tunFd = vpnInterface?.fd ?: throw IllegalStateException("VPN interface fd is not available")
        val key = Key().apply {
            setDevice("fd://$tunFd")
            setMTU(VPN_MTU.toLong())
            setProxy("socks5://127.0.0.1:$socksPort")
            setLogLevel("info")
        }

        // Ensure no stale goroutine is left from a previous run.
        stopTun2Socks()
        Engine.insert(key)
        tun2SocksJob = serviceScope.launch(Dispatchers.IO) {
            try {
                logBuffer.append("[INFO] Starting tun2socks bridge on fd=$tunFd socks=127.0.0.1:$socksPort")
                Engine.start()
                logBuffer.append("[WARN] tun2socks bridge exited")
            } catch (e: Exception) {
                logBuffer.append("[ERROR] tun2socks failed: ${e.message}")
                broadcastState(VpnState.FAILED, "tun2socks failed: ${e.message}")
            }
        }
    }

    private fun stopTun2Socks() {
        tun2SocksJob?.cancel()
        tun2SocksJob = null
        // Some ROM/device combos can crash process on Engine.stop(); tun fd close triggers exit anyway.
        // We intentionally avoid hard stop here to keep the app process stable on disconnect.
    }

    private fun startTrafficMonitoring() {
        stopTrafficMonitoring()
        TrafficMonitor.resetAll()
        trafficMonitorJob = serviceScope.launch(Dispatchers.IO) {
            var lastTx = TrafficStats.getTotalTxBytes().coerceAtLeast(0L)
            var lastRx = TrafficStats.getTotalRxBytes().coerceAtLeast(0L)
            while (isActive) {
                delay(1000)
                val currentTx = TrafficStats.getTotalTxBytes().coerceAtLeast(0L)
                val currentRx = TrafficStats.getTotalRxBytes().coerceAtLeast(0L)
                val upload = (currentTx - lastTx).coerceAtLeast(0L)
                val download = (currentRx - lastRx).coerceAtLeast(0L)
                lastTx = currentTx
                lastRx = currentRx

                TrafficMonitor.updateSpeeds(upload, download)
                TrafficMonitor.addTraffic(upload, download)
                runCatching { preferencesManager.addTraffic(upload, download) }
                runCatching { preferencesManager.setCurrentSpeed(upload, download) }
            }
        }
    }

    private fun stopTrafficMonitoring() {
        trafficMonitorJob?.cancel()
        trafficMonitorJob = null
        TrafficMonitor.resetAll()
        serviceScope.launch(Dispatchers.IO) {
            runCatching { preferencesManager.resetTraffic() }
            runCatching { preferencesManager.resetCurrentSpeed() }
        }
    }

    private fun disconnect() {
        serviceScope.launch(Dispatchers.IO) {
            disconnectInternal()
        }
    }

    private fun disconnectInternal() {
        try {
            stopTrafficMonitoring()
            stopTun2Socks()
            vpnInterface?.close()
            vpnInterface = null
            xrayProcessManager.stop()
            logBuffer.append("[INFO] VPN disconnected")
            broadcastState(VpnState.DISCONNECTED, null)
        } finally {
            stopForeground(STOP_FOREGROUND_REMOVE)
        }
    }

    private fun broadcastState(state: VpnState, error: String?) {
        sendBroadcast(Intent(VpnStateBroadcast.ACTION_STATE_CHANGED).apply {
            setPackage(packageName)
            putExtra(VpnStateBroadcast.EXTRA_STATE, state.name)
            putExtra(VpnStateBroadcast.EXTRA_ERROR, error)
        })
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(CHANNEL_ID, "VPN Connection", NotificationManager.IMPORTANCE_LOW)
                .apply { setShowBadge(false) }
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    private fun createNotification(content: String): Notification {
        val pendingIntent = PendingIntent.getActivity(
            this, 0, Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val disconnectIntent = PendingIntent.getService(
            this, 0, Intent(this, TAMVpnService::class.java).apply { action = ACTION_DISCONNECT },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("TAM Tunnel")
            .setContentText(content)
            .setSmallIcon(android.R.drawable.ic_lock_lock)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Disconnect", disconnectIntent)
            .build()
    }

    private fun updateNotification(content: String) {
        getSystemService(NotificationManager::class.java).notify(NOTIFICATION_ID, createNotification(content))
    }

    override fun onDestroy() {
        disconnectInternal()
        serviceScope.cancel()
        super.onDestroy()
    }
}
