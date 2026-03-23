package com.tamtunnel.app.ui.screen

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tamtunnel.app.R
import com.tamtunnel.app.ui.viewmodel.HomeViewModel
import com.tamtunnel.app.utils.TrafficMonitor
import com.tamtunnel.app.vpn.VpnState
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onServersClick: () -> Unit,
    onLogsClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onDrawerOpen: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val selectedServer by viewModel.selectedServer.collectAsState()
    val vpnState by viewModel.vpnState.collectAsState()
    val connectionError by viewModel.connectionError.collectAsState()
    val uploadSpeed by viewModel.uploadSpeed.collectAsState()
    val downloadSpeed by viewModel.downloadSpeed.collectAsState()
    val totalUpload by viewModel.totalUpload.collectAsState()
    val totalDownload by viewModel.totalDownload.collectAsState()
    val connectionDuration by viewModel.connectionDuration.collectAsState()
    val publicIp by viewModel.publicIp.collectAsState()
    val serverLocation by viewModel.serverLocation.collectAsState()
    val livePing by viewModel.livePing.collectAsState()
    val showPublicIp by viewModel.showPublicIp.collectAsState()
    val showConnectionPing by viewModel.showConnectionPing.collectAsState()
    val showServerLocation by viewModel.showServerLocation.collectAsState()
    val localProxyEnabled by viewModel.localProxyEnabled.collectAsState()
    val localSocksPort by viewModel.localSocksPort.collectAsState()
    val localHttpPort by viewModel.localHttpPort.collectAsState()

    val isConnected = vpnState == VpnState.CONNECTED
    val isConnecting = vpnState == VpnState.CONNECTING

    // Fetch connection info when connected
    LaunchedEffect(isConnected) {
        if (isConnected) {
            delay(1500)
            viewModel.fetchConnectionInfo()
        }
    }

    // Traffic graph data
    val uploadHistory = remember { mutableStateListOf<Float>() }
    val downloadHistory = remember { mutableStateListOf<Float>() }
    LaunchedEffect(isConnected) {
        while (isConnected) {
            delay(1000)
            uploadHistory.add(uploadSpeed.toFloat())
            downloadHistory.add(downloadSpeed.toFloat())
            if (uploadHistory.size > 60) uploadHistory.removeFirst()
            if (downloadHistory.size > 60) downloadHistory.removeFirst()
        }
    }

    val buttonColor by animateColorAsState(
        targetValue = when (vpnState) {
            VpnState.CONNECTED -> MaterialTheme.colorScheme.primary
            VpnState.CONNECTING -> MaterialTheme.colorScheme.tertiary
            VpnState.FAILED -> MaterialTheme.colorScheme.error
            else -> MaterialTheme.colorScheme.surfaceVariant
        }, label = "buttonColor"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TAM Tunnel", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onDrawerOpen) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                },
                actions = {
                    IconButton(onClick = onLogsClick) { Icon(Icons.Default.List, contentDescription = "Logs") }
                    IconButton(onClick = onSettingsClick) { Icon(Icons.Default.Settings, contentDescription = "Settings") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            connectionError?.let { error ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Warning, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(error, color = MaterialTheme.colorScheme.onErrorContainer)
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            Icon(
                painter = painterResource(R.drawable.logo),
                contentDescription = "TAM Tunnel",
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(20.dp))

            // Connect button
            Button(
                onClick = { if (isConnected) viewModel.disconnect() else viewModel.connect() },
                modifier = Modifier.size(160.dp).clip(CircleShape),
                enabled = !isConnecting,
                colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        if (isConnected) Icons.Default.Stop else Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(36.dp)
                    )
                    Text(
                        when {
                            isConnecting -> "Connecting..."
                            isConnected -> "Disconnect"
                            else -> "Connect"
                        },
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (isConnected) {
                Spacer(modifier = Modifier.height(12.dp))
                Text("Connected: ${viewModel.formatDuration(connectionDuration)}", style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Server card
            selectedServer?.let { server ->
                Card(modifier = Modifier.fillMaxWidth(), onClick = onServersClick) {
                    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Current Server", style = MaterialTheme.typography.labelMedium)
                            Text(server.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            if (server.ping > 0) Text("Ping: ${server.ping} ms", style = MaterialTheme.typography.bodySmall)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null)
                    }
                }
            } ?: Card(
                modifier = Modifier.fillMaxWidth(), onClick = onServersClick,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("No server selected", style = MaterialTheme.typography.bodyLarge)
                    Text("Tap to select", style = MaterialTheme.typography.bodySmall)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Connection info (only when connected)
            if (isConnected) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        if (showPublicIp) {
                            SettingsInfoRow("Public IP", publicIp ?: "Fetching...")
                        }
                        if (showServerLocation && !serverLocation.isNullOrEmpty()) {
                            SettingsInfoRow("Location", serverLocation!!)
                        }
                        if (showConnectionPing && livePing > 0) {
                            SettingsInfoRow("Live Ping", "${livePing} ms")
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Speed
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                SpeedColumn("Upload", uploadSpeed)
                SpeedColumn("Download", downloadSpeed)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Traffic graph
            if (isConnected && (uploadHistory.isNotEmpty() || downloadHistory.isNotEmpty())) {
                Text("Traffic", style = MaterialTheme.typography.labelMedium)
                Spacer(modifier = Modifier.height(4.dp))
                TrafficGraph(
                    uploadData = uploadHistory,
                    downloadData = downloadHistory,
                    modifier = Modifier.fillMaxWidth().height(80.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Total traffic
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Total Upload", style = MaterialTheme.typography.labelSmall)
                        Text(TrafficMonitor.formatBytes(totalUpload), style = MaterialTheme.typography.bodyMedium)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Total Download", style = MaterialTheme.typography.labelSmall)
                        Text(TrafficMonitor.formatBytes(totalDownload), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            // Local proxy info
            if (isConnected && localProxyEnabled) {
                Spacer(modifier = Modifier.height(16.dp))
                Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Local Proxy Active", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onTertiaryContainer)
                        Text("SOCKS: 0.0.0.0:$localSocksPort", style = MaterialTheme.typography.bodySmall)
                        Text("HTTP: 0.0.0.0:$localHttpPort", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun SpeedColumn(label: String, speed: Long) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, style = MaterialTheme.typography.labelSmall)
        Text(TrafficMonitor.formatBytes(speed) + "/s", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun SettingsInfoRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun TrafficGraph(uploadData: List<Float>, downloadData: List<Float>, modifier: Modifier = Modifier) {
    val uploadColor = MaterialTheme.colorScheme.primary
    val downloadColor = MaterialTheme.colorScheme.tertiary

    Canvas(modifier = modifier) {
        val maxVal = maxOf(
            uploadData.maxOrNull() ?: 1f,
            downloadData.maxOrNull() ?: 1f,
            1f
        )
        fun drawLine(data: List<Float>, color: Color) {
            if (data.size < 2) return
            val path = Path()
            val stepX = size.width / (data.size - 1).coerceAtLeast(1)
            data.forEachIndexed { index, value ->
                val x = index * stepX
                val y = size.height - (value / maxVal * size.height)
                if (index == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            drawPath(path, color, style = Stroke(width = 2f))
        }
        drawLine(uploadData, uploadColor)
        drawLine(downloadData, downloadColor)
    }
}
