package com.tamtunnel.app.ui.screen

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tamtunnel.app.ui.viewmodel.ServerEditViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServerEditScreen(
    onBack: () -> Unit,
    serverId: Long? = null,
    viewModel: ServerEditViewModel = hiltViewModel()
) {
    val name by viewModel.name.collectAsState()
    val address by viewModel.address.collectAsState()
    val port by viewModel.port.collectAsState()
    val uuidOrPassword by viewModel.uuidOrPassword.collectAsState()
    val network by viewModel.network.collectAsState()
    val security by viewModel.security.collectAsState()
    val sni by viewModel.sni.collectAsState()
    val fingerprint by viewModel.fingerprint.collectAsState()
    val publicKey by viewModel.publicKey.collectAsState()
    val shortId by viewModel.shortId.collectAsState()
    val path by viewModel.path.collectAsState()
    val host by viewModel.host.collectAsState()
    val serviceName by viewModel.serviceName.collectAsState()
    val protocol by viewModel.protocol.collectAsState()

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.savedEvent.collect { success ->
            if (success) onBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (viewModel.isEditing) "Edit Server" else "Add Server",
                        fontWeight = FontWeight.Bold
                    )
                },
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
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DropdownField(
                label = "Protocol",
                options = listOf("vless", "vmess", "trojan", "shadowsocks"),
                selected = protocol,
                onSelect = { viewModel.protocol.value = it }
            )

            OutlinedTextField(
                value = name,
                onValueChange = { viewModel.name.value = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = address,
                    onValueChange = { viewModel.address.value = it },
                    label = { Text("Address") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                OutlinedTextField(
                    value = port,
                    onValueChange = { viewModel.port.value = it },
                    label = { Text("Port") },
                    modifier = Modifier.width(100.dp),
                    singleLine = true
                )
            }

            val secretLabel = when (protocol) {
                "vless", "vmess" -> "UUID"
                else -> "Password"
            }
            OutlinedTextField(
                value = uuidOrPassword,
                onValueChange = { viewModel.uuidOrPassword.value = it },
                label = { Text(secretLabel) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            DropdownField(
                label = "Network",
                options = listOf("tcp", "ws", "grpc", "h2"),
                selected = network,
                onSelect = { viewModel.network.value = it }
            )

            DropdownField(
                label = "Security",
                options = listOf("none", "tls", "reality"),
                selected = security,
                onSelect = { viewModel.security.value = it }
            )

            OutlinedTextField(
                value = sni,
                onValueChange = { viewModel.sni.value = it },
                label = { Text("SNI") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = fingerprint,
                onValueChange = { viewModel.fingerprint.value = it },
                label = { Text("Fingerprint") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = publicKey,
                onValueChange = { viewModel.publicKey.value = it },
                label = { Text("Public Key") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = shortId,
                onValueChange = { viewModel.shortId.value = it },
                label = { Text("Short ID") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = path,
                onValueChange = { viewModel.path.value = it },
                label = { Text("Path") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = host,
                onValueChange = { viewModel.host.value = it },
                label = { Text("Host") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = serviceName,
                onValueChange = { viewModel.serviceName.value = it },
                label = { Text("Service Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { viewModel.saveServer() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }

            if (viewModel.isEditing) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { viewModel.deleteServer() },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Delete")
                    }
                    OutlinedButton(
                        onClick = { viewModel.duplicateServer() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            Icons.Default.ContentCopy,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Duplicate")
                    }
                    OutlinedButton(
                        onClick = {
                            val link = viewModel.shareServer()
                            if (link.isNotEmpty()) {
                                val clipboard = context.getSystemService(
                                    Context.CLIPBOARD_SERVICE
                                ) as ClipboardManager
                                clipboard.setPrimaryClip(
                                    ClipData.newPlainText("server", link)
                                )
                                Toast.makeText(context, "Link copied", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            Icons.Default.Share,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Share")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DropdownField(
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    }
                )
            }
        }
    }
}
