package com.tamtunnel.app.ui.screen

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions
import com.tamtunnel.app.database.entity.ServerEntity
import com.tamtunnel.app.ui.viewmodel.ServersViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun ServersScreen(
    onBack: () -> Unit,
    onEditServer: (Long) -> Unit = {},
    onAddServer: () -> Unit = {},
    viewModel: ServersViewModel = hiltViewModel()
) {
    val servers by viewModel.servers.collectAsState()
    val isPinging by viewModel.isPinging.collectAsState()
    val importError by viewModel.importError.collectAsState()
    val importSuccess by viewModel.importSuccess.collectAsState()
    val context = LocalContext.current

    var showImportMenu by remember { mutableStateOf(false) }
    var showLinkDialog by remember { mutableStateOf(false) }
    var showUrlDialog by remember { mutableStateOf(false) }
    var importText by remember { mutableStateOf("") }

    val filePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let {
            try {
                val input = context.contentResolver.openInputStream(it)
                val content = input?.bufferedReader()?.readText() ?: ""
                input?.close()
                viewModel.importFromFile(content)
            } catch (e: Exception) {
                Toast.makeText(context, "Failed to read file", Toast.LENGTH_SHORT).show()
            }
        }
    }

    val qrScannerLauncher = rememberLauncherForActivityResult(
        contract = ScanContract()
    ) { result ->
        val contents = result.contents
        if (!contents.isNullOrBlank()) {
            viewModel.importFromQr(contents)
        } else {
            Toast.makeText(context, "QR scan canceled", Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(importError) {
        importError?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            viewModel.clearImportError()
        }
    }
    LaunchedEffect(importSuccess) {
        if (importSuccess) {
            Toast.makeText(context, "Imported successfully", Toast.LENGTH_SHORT).show()
            viewModel.clearImportSuccess()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.14f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Servers", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    },
                    actions = {
                        IconButton(onClick = { viewModel.pingAll() }, enabled = !isPinging) {
                            Icon(Icons.Default.Refresh, contentDescription = "Ping all")
                        }
                        Box {
                            IconButton(onClick = { showImportMenu = true }) {
                                Icon(Icons.Default.Add, contentDescription = "Add")
                            }
                            DropdownMenu(expanded = showImportMenu, onDismissRequest = { showImportMenu = false }) {
                                DropdownMenuItem(text = { Text("Add Manually") }, onClick = { showImportMenu = false; onAddServer() })
                                DropdownMenuItem(text = { Text("Import from Link") }, onClick = { showImportMenu = false; showLinkDialog = true })
                                DropdownMenuItem(text = { Text("Import from URL") }, onClick = { showImportMenu = false; showUrlDialog = true })
                                DropdownMenuItem(text = { Text("Import from File") }, onClick = {
                                    showImportMenu = false
                                    filePicker.launch(arrayOf("application/json", "text/plain", "*/*"))
                                })
                                DropdownMenuItem(text = { Text("Scan QR Code") }, onClick = {
                                    showImportMenu = false
                                    qrScannerLauncher.launch(
                                        ScanOptions().apply {
                                            setDesiredBarcodeFormats(ScanOptions.QR_CODE)
                                            setPrompt("Scan V2Ray/Xray QR code")
                                            setBeepEnabled(false)
                                            setOrientationLocked(false)
                                        }
                                    )
                                })
                            }
                        }
                    }
                )
            }
        ) { padding ->
            if (servers.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                    ElevatedCard {
                        Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("No servers yet", style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedButton(onClick = { showLinkDialog = true }) { Text("Import from Link") }
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(servers, key = { it.id }) { server ->
                        ServerItem(
                            server = server,
                            isPinging = isPinging,
                            onSelect = { viewModel.selectServer(server) },
                            onPing = { viewModel.pingServer(server) },
                            onDelete = { viewModel.deleteServer(server) },
                            onEdit = { onEditServer(server.id) }
                        )
                    }
                }
            }
        }
    }

    if (showLinkDialog) {
        AlertDialog(
            onDismissRequest = { showLinkDialog = false },
            title = { Text("Import from Link") },
            text = {
                OutlinedTextField(
                    value = importText,
                    onValueChange = { importText = it },
                    placeholder = { Text("Paste vless://, vmess://, trojan:// or ss:// links") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4
                )
            },
            confirmButton = {
                TextButton(onClick = { viewModel.importFromText(importText); importText = ""; showLinkDialog = false }) { Text("Import") }
            },
            dismissButton = { TextButton(onClick = { showLinkDialog = false }) { Text("Cancel") } }
        )
    }

    if (showUrlDialog) {
        AlertDialog(
            onDismissRequest = { showUrlDialog = false },
            title = { Text("Import from URL") },
            text = {
                OutlinedTextField(
                    value = importText,
                    onValueChange = { importText = it },
                    placeholder = { Text("https://example.com/config.txt") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(onClick = { viewModel.importFromUrl(importText); importText = ""; showUrlDialog = false }) { Text("Fetch") }
            },
            dismissButton = { TextButton(onClick = { showUrlDialog = false }) { Text("Cancel") } }
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ServerItem(
    server: ServerEntity,
    isPinging: Boolean,
    onSelect: () -> Unit,
    onPing: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = onSelect,
                onLongClick = { showMenu = true }
            )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(server.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Medium)
                Text(
                    "${server.address}:${server.port}  ${server.protocol.uppercase()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (server.ping > 0) {
                    val pingColor = when {
                        server.ping < 100 -> Color(0xFF4CAF50)
                        server.ping < 300 -> Color(0xFFFFC107)
                        else -> Color(0xFFF44336)
                    }
                    Text("${server.ping} ms", style = MaterialTheme.typography.labelSmall, color = pingColor)
                }
            }
            if (server.ping <= 0 && !isPinging) {
                TextButton(onClick = onPing) { Text("Ping") }
            }
            Box {
                IconButton(onClick = { showMenu = true }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "Options")
                }
                DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                    DropdownMenuItem(text = { Text("Edit") }, onClick = { showMenu = false; onEdit() })
                    DropdownMenuItem(text = { Text("Delete") }, onClick = { showMenu = false; onDelete() })
                }
            }
        }
    }
}
