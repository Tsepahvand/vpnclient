package com.tamtunnel.app.ui.screen

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tamtunnel.app.ui.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onSplitTunneling: () -> Unit = {},
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val isDarkMode by viewModel.isDarkMode.collectAsState()
    val dnsServers by viewModel.dnsServers.collectAsState()
    val autoConnect by viewModel.autoConnect.collectAsState()
    val autoReconnect by viewModel.autoReconnect.collectAsState()
    val smartPing by viewModel.smartPing.collectAsState()
    val autoFastestServer by viewModel.autoFastestServer.collectAsState()
    val autoUpdateSubscription by viewModel.autoUpdateSubscription.collectAsState()
    val muxEnabled by viewModel.muxEnabled.collectAsState()
    val muxConcurrency by viewModel.muxConcurrency.collectAsState()
    val fragmentEnabled by viewModel.fragmentEnabled.collectAsState()
    val fragmentPackets by viewModel.fragmentPackets.collectAsState()
    val fragmentLength by viewModel.fragmentLength.collectAsState()
    val fragmentInterval by viewModel.fragmentInterval.collectAsState()
    val showPublicIp by viewModel.showPublicIp.collectAsState()
    val showConnectionPing by viewModel.showConnectionPing.collectAsState()
    val showServerLocation by viewModel.showServerLocation.collectAsState()
    val localProxyEnabled by viewModel.localProxyEnabled.collectAsState()
    val localSocksPort by viewModel.localSocksPort.collectAsState()
    val localHttpPort by viewModel.localHttpPort.collectAsState()

    var dnsInput by remember { mutableStateOf(dnsServers) }
    LaunchedEffect(dnsServers) { dnsInput = dnsServers }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.13f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
    ) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.86f),
            topBar = {
                TopAppBar(
                    title = { Text("Settings", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(padding)
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SettingsSection("Connection") {
                    SettingsSwitch("Auto Connect", autoConnect) { viewModel.setAutoConnect(it) }
                    SettingsSwitch("Auto Reconnect", autoReconnect) { viewModel.setAutoReconnect(it) }
                    SettingsSwitch("Smart Ping", smartPing) { viewModel.setSmartPing(it) }
                    SettingsSwitch("Auto Select Fastest Server", autoFastestServer) { viewModel.setAutoFastestServer(it) }
                    SettingsSwitch("Auto Update Subscription", autoUpdateSubscription) { viewModel.setAutoUpdateSubscription(it) }
                }

                SettingsSection("DNS") {
                    OutlinedTextField(
                        value = dnsInput,
                        onValueChange = { dnsInput = it },
                        label = { Text("DNS Servers (comma separated)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    TextButton(onClick = { viewModel.setDnsServers(dnsInput) }) { Text("Apply DNS") }
                }

                SettingsSection("Advanced - MUX") {
                    SettingsSwitch("Enable MUX", muxEnabled) { viewModel.setMuxEnabled(it) }
                    if (muxEnabled) {
                        var concurrencyInput by remember { mutableStateOf(muxConcurrency.toString()) }
                        LaunchedEffect(muxConcurrency) { concurrencyInput = muxConcurrency.toString() }
                        OutlinedTextField(
                            value = concurrencyInput,
                            onValueChange = {
                                concurrencyInput = it
                                it.toIntOrNull()?.let { v -> viewModel.setMuxConcurrency(v) }
                            },
                            label = { Text("MUX Concurrency") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                SettingsSection("Advanced - Fragment") {
                    SettingsSwitch("Enable Fragment", fragmentEnabled) { viewModel.setFragmentEnabled(it) }
                    if (fragmentEnabled) {
                        var packetsInput by remember { mutableStateOf(fragmentPackets) }
                        var lengthInput by remember { mutableStateOf(fragmentLength) }
                        var intervalInput by remember { mutableStateOf(fragmentInterval) }
                        LaunchedEffect(fragmentPackets) { packetsInput = fragmentPackets }
                        LaunchedEffect(fragmentLength) { lengthInput = fragmentLength }
                        LaunchedEffect(fragmentInterval) { intervalInput = fragmentInterval }

                        OutlinedTextField(
                            value = packetsInput,
                            onValueChange = { packetsInput = it; viewModel.setFragmentPackets(it) },
                            label = { Text("Packets (e.g. tlshello)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = lengthInput,
                            onValueChange = { lengthInput = it; viewModel.setFragmentLength(it) },
                            label = { Text("Length (e.g. 100-200)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = intervalInput,
                            onValueChange = { intervalInput = it; viewModel.setFragmentInterval(it) },
                            label = { Text("Interval (e.g. 10-20)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                SettingsSection("Routing") {
                    OutlinedButton(
                        onClick = onSplitTunneling,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Split Tunneling (Per-App VPN)") }
                }

                SettingsSection("Connection Info Display") {
                    SettingsSwitch("Show Public IP", showPublicIp) { viewModel.setShowPublicIp(it) }
                    SettingsSwitch("Show TCP Ping / Real Delay", showConnectionPing) { viewModel.setShowConnectionPing(it) }
                    SettingsSwitch("Show Server Location", showServerLocation) { viewModel.setShowServerLocation(it) }
                }

                SettingsSection("Local Proxy Sharing") {
                    SettingsSwitch("Enable Local Proxy", localProxyEnabled) { viewModel.setLocalProxyEnabled(it) }
                    if (localProxyEnabled) {
                        var socksInput by remember { mutableStateOf(localSocksPort.toString()) }
                        var httpInput by remember { mutableStateOf(localHttpPort.toString()) }
                        LaunchedEffect(localSocksPort) { socksInput = localSocksPort.toString() }
                        LaunchedEffect(localHttpPort) { httpInput = localHttpPort.toString() }
                        OutlinedTextField(
                            value = socksInput,
                            onValueChange = { socksInput = it; it.toIntOrNull()?.let { p -> viewModel.setLocalSocksPort(p) } },
                            label = { Text("SOCKS Port") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = httpInput,
                            onValueChange = { httpInput = it; it.toIntOrNull()?.let { p -> viewModel.setLocalHttpPort(p) } },
                            label = { Text("HTTP Port") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("SOCKS: 127.0.0.1:$localSocksPort", style = MaterialTheme.typography.bodyMedium)
                                Text("HTTP: 127.0.0.1:$localHttpPort", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }

                SettingsSection("Interface") {
                    SettingsSwitch("Dark Mode", isDarkMode) { viewModel.setDarkMode(it) }
                }

                SettingsSection("About") {
                    SettingsRow("App Version", viewModel.appVersion)
                    SettingsRow("Core Version", viewModel.coreVersion)
                }

                SettingsSection("Support") {
                    TextButton(onClick = {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/TAMtunnel")))
                    }) { Text("Channel : t.me/TAMtunnel") }
                    TextButton(onClick = {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/TAMtunnel_bot")))
                    }) { Text("Bot : t.me/TAMtunnel_bot") }
                }
                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 4.dp)
    )
}

@Composable
private fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp)) {
            SectionHeader(title)
            Spacer(modifier = Modifier.height(4.dp))
            content()
        }
    }
}

@Composable
private fun SettingsSwitch(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun SettingsRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label)
        Text(value, fontWeight = FontWeight.Medium)
    }
}
