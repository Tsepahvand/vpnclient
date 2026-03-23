package com.tamtunnel.app.ui.screen

import android.app.Activity
import android.net.VpnService
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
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
    val context = LocalContext.current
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
    val tcpPing by viewModel.tcpPing.collectAsState()
    val realDelay by viewModel.realDelay.collectAsState()
    val isMeasuringTcpPing by viewModel.isMeasuringTcpPing.collectAsState()
    val isMeasuringRealDelay by viewModel.isMeasuringRealDelay.collectAsState()
    val showPublicIp by viewModel.showPublicIp.collectAsState()
    val showConnectionPing by viewModel.showConnectionPing.collectAsState()
    val showServerLocation by viewModel.showServerLocation.collectAsState()
    val localProxyEnabled by viewModel.localProxyEnabled.collectAsState()
    val localSocksPort by viewModel.localSocksPort.collectAsState()
    val localHttpPort by viewModel.localHttpPort.collectAsState()

    val isConnected = vpnState == VpnState.CONNECTED
    val isConnecting = vpnState == VpnState.CONNECTING
    val activity = context as? Activity
    val shouldAutoConnect = remember(activity) {
        activity?.intent?.getBooleanExtra("autotest_connect", false) == true
    }
    val shouldAutoMeasureLatency = remember(activity) {
        activity?.intent?.getBooleanExtra("autotest_latency", false) == true
    }
    val shouldAutoDisconnect = remember(activity) {
        activity?.intent?.getBooleanExtra("autotest_disconnect", false) == true
    }
    var autoConnectTriggered by rememberSaveable { mutableStateOf(false) }
    var autoDisconnectTriggered by rememberSaveable { mutableStateOf(false) }
    var autoLatencyTriggered by rememberSaveable { mutableStateOf(false) }

    val vpnPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            viewModel.connectAfterPermissionGranted()
        } else {
            viewModel.onVpnPermissionDenied()
        }
    }

    val requestConnect: () -> Unit = {
        val prepareIntent = VpnService.prepare(context)
        if (prepareIntent != null) {
            vpnPermissionLauncher.launch(prepareIntent)
        } else {
            viewModel.connectAfterPermissionGranted()
        }
    }

    LaunchedEffect(shouldAutoConnect, isConnected, isConnecting, autoConnectTriggered) {
        if (shouldAutoConnect && !autoConnectTriggered && !isConnected && !isConnecting) {
            autoConnectTriggered = true
            requestConnect()
        }
    }
    LaunchedEffect(shouldAutoDisconnect, isConnected, autoDisconnectTriggered) {
        if (shouldAutoDisconnect && isConnected && !autoDisconnectTriggered) {
            autoDisconnectTriggered = true
            viewModel.disconnect()
        }
    }
    LaunchedEffect(shouldAutoMeasureLatency, isConnected, autoLatencyTriggered) {
        if (shouldAutoMeasureLatency && isConnected && !autoLatencyTriggered) {
            autoLatencyTriggered = true
            viewModel.refreshRealDelay()
        }
    }
    LaunchedEffect(isConnected) {
        if (isConnected) {
            delay(1800)
            viewModel.refreshRealDelay()
        }
    }

    // Fetch connection info periodically when connected
    LaunchedEffect(isConnected) {
        if (isConnected) {
            delay(1200)
            while (isConnected) {
                viewModel.fetchConnectionInfo()
                delay(10_000)
            }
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

    val statusText = when (vpnState) {
        VpnState.CONNECTED -> "Connected"
        VpnState.CONNECTING -> "Connecting"
        VpnState.FAILED -> "Failed"
        else -> "Disconnected"
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.16f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("TAM Tunnel", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(10.dp))
                            StatusPill(text = statusText, vpnState = vpnState)
                        }
                    },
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
                    .padding(horizontal = 18.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                connectionError?.let { error ->
                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.onErrorContainer)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(error, color = MaterialTheme.colorScheme.onErrorContainer)
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                }

                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.logo),
                            contentDescription = "TAM Tunnel",
                            modifier = Modifier.size(40.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        HeroConnectButton(
                            isConnected = isConnected,
                            isConnecting = isConnecting,
                            buttonColor = buttonColor,
                            onClick = {
                                if (isConnected) viewModel.disconnect() else requestConnect()
                            }
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            if (isConnected) "Connected: ${viewModel.formatDuration(connectionDuration)}" else "Tap to connect securely",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onServersClick
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Dns, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Current Server", style = MaterialTheme.typography.labelMedium)
                            Text(
                                selectedServer?.name ?: "No server selected",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text("Tap to choose server", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (isConnected) {
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Connection Details", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.height(8.dp))
                            if (showPublicIp) {
                                SettingsInfoRow("Public IP", publicIp ?: "Fetching...")
                            }
                            if (showServerLocation && !serverLocation.isNullOrEmpty()) {
                                SettingsInfoRow("Location", serverLocation!!)
                            }
                            if (showConnectionPing) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { viewModel.refreshTcpPing() }
                                        .padding(vertical = 2.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        "TCP Ping",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        when {
                                            isMeasuringTcpPing -> "Measuring..."
                                            tcpPing > 0 -> "${tcpPing} ms"
                                            else -> "Click to measure"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { viewModel.refreshRealDelay() }
                                        .padding(vertical = 2.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        "Real Delay",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        when {
                                            isMeasuringRealDelay -> "Measuring..."
                                            realDelay > 0 -> "${realDelay} ms"
                                            else -> "Tap to retry"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ModernMetricCard(
                        modifier = Modifier.weight(1f),
                        title = "Upload",
                        value = "${TrafficMonitor.formatBytes(uploadSpeed)}/s",
                        icon = Icons.Default.Upload
                    )
                    ModernMetricCard(
                        modifier = Modifier.weight(1f),
                        title = "Download",
                        value = "${TrafficMonitor.formatBytes(downloadSpeed)}/s",
                        icon = Icons.Default.Download
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Traffic", style = MaterialTheme.typography.labelMedium)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.ShowChart, contentDescription = null, modifier = Modifier.size(14.dp), tint = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Live", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        TrafficGraph(
                            uploadData = uploadHistory,
                            downloadData = downloadHistory,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(90.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Total Upload: ${TrafficMonitor.formatBytes(totalUpload)}", style = MaterialTheme.typography.bodySmall)
                            Text("Total Download: ${TrafficMonitor.formatBytes(totalDownload)}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }

                if (isConnected && localProxyEnabled) {
                    Spacer(modifier = Modifier.height(12.dp))
                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Local Proxy Active", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onTertiaryContainer)
                            Text("SOCKS: 0.0.0.0:$localSocksPort", style = MaterialTheme.typography.bodySmall)
                            Text("HTTP: 0.0.0.0:$localHttpPort", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun StatusPill(text: String, vpnState: VpnState) {
    val bg = when (vpnState) {
        VpnState.CONNECTED -> MaterialTheme.colorScheme.primaryContainer
        VpnState.CONNECTING -> MaterialTheme.colorScheme.tertiaryContainer
        VpnState.FAILED -> MaterialTheme.colorScheme.errorContainer
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val fg = when (vpnState) {
        VpnState.CONNECTED -> MaterialTheme.colorScheme.onPrimaryContainer
        VpnState.CONNECTING -> MaterialTheme.colorScheme.onTertiaryContainer
        VpnState.FAILED -> MaterialTheme.colorScheme.onErrorContainer
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(bg)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(text, style = MaterialTheme.typography.labelSmall, color = fg, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun HeroConnectButton(
    isConnected: Boolean,
    isConnecting: Boolean,
    buttonColor: Color,
    onClick: () -> Unit
) {
    val pulse = if (isConnecting) {
        val transition = rememberInfiniteTransition(label = "pulse")
        transition.animateFloat(
            initialValue = 1f,
            targetValue = 1.06f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 700, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "pulseScale"
        ).value
    } else {
        1f
    }
    Button(
        onClick = onClick,
        modifier = Modifier
            .size(164.dp)
            .scale(pulse)
            .clip(CircleShape),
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
}

@Composable
private fun ModernMetricCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    ElevatedCard(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(title, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(value, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            }
        }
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
