package com.tamtunnel.app.ui

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.tamtunnel.app.ui.navigation.NavGraph
import com.tamtunnel.app.ui.navigation.Screen
import com.tamtunnel.app.ui.theme.TAMTunnelTheme
import com.tamtunnel.app.ui.viewmodel.AppViewModel
import com.tamtunnel.app.vpn.VpnState
import com.tamtunnel.app.vpn.VpnStateBroadcast
import com.tamtunnel.app.vpn.VpnStateManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var vpnStateManager: VpnStateManager

    private val vpnStateReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action == VpnStateBroadcast.ACTION_STATE_CHANGED) {
                val stateStr = intent.getStringExtra(VpnStateBroadcast.EXTRA_STATE)
                val error = intent.getStringExtra(VpnStateBroadcast.EXTRA_ERROR)
                val state = try { VpnState.valueOf(stateStr ?: "DISCONNECTED") } catch (_: Exception) { VpnState.DISCONNECTED }
                vpnStateManager.updateState(state, error)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(vpnStateReceiver, IntentFilter(VpnStateBroadcast.ACTION_STATE_CHANGED), Context.RECEIVER_NOT_EXPORTED)
        } else {
            @Suppress("DEPRECATION")
            registerReceiver(vpnStateReceiver, IntentFilter(VpnStateBroadcast.ACTION_STATE_CHANGED))
        }

        setContent {
            val appViewModel: AppViewModel = hiltViewModel()
            val isDarkMode by appViewModel.isDarkMode.collectAsState(initial = false)
            TAMTunnelTheme(darkTheme = isDarkMode) {
                MainContent()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        try { unregisterReceiver(vpnStateReceiver) } catch (_: Exception) {}
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainContent() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(modifier = Modifier.width(280.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                                    MaterialTheme.colorScheme.surface
                                )
                            )
                        )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("TAM Tunnel", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Secure VPN Client", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Divider()

                val items = listOf(
                    Triple(Screen.Home.route, "Home", Icons.Default.Home),
                    Triple(Screen.Servers.route, "Servers", Icons.Default.Dns),
                    Triple(Screen.Subscriptions.route, "Subscriptions", Icons.Default.Link),
                    Triple(Screen.Logs.route, "Logs", Icons.Default.List),
                    Triple(Screen.Settings.route, "Settings", Icons.Default.Settings),
                    Triple(Screen.About.route, "About", Icons.Default.Info)
                )

                items.forEach { (route, label, icon) ->
                    val selected = currentRoute == route
                    NavigationDrawerItem(
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) },
                        selected = selected,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(route) {
                                popUpTo(Screen.Home.route) { inclusive = route == Screen.Home.route }
                                launchSingleTop = true
                            }
                        },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                }
            }
        }
    ) {
        NavGraph(
            navController = navController,
            onDrawerOpen = { scope.launch { drawerState.open() } }
        )
    }
}
