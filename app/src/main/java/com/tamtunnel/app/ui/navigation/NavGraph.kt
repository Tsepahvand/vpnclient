package com.tamtunnel.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.tamtunnel.app.ui.screen.*

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Servers : Screen("servers")
    object Logs : Screen("logs")
    object Settings : Screen("settings")
    object Subscriptions : Screen("subscriptions")
    object About : Screen("about")
    object SplitTunneling : Screen("split_tunneling")
    object ServerEdit : Screen("server_edit/{serverId}") {
        fun createRoute(serverId: Long) = "server_edit/$serverId"
    }
    object ServerAdd : Screen("server_add")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    onDrawerOpen: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onServersClick = { navController.navigate(Screen.Servers.route) },
                onLogsClick = { navController.navigate(Screen.Logs.route) },
                onSettingsClick = { navController.navigate(Screen.Settings.route) },
                onDrawerOpen = onDrawerOpen
            )
        }
        composable(Screen.Servers.route) {
            ServersScreen(
                onBack = { navController.popBackStack() },
                onEditServer = { id -> navController.navigate(Screen.ServerEdit.createRoute(id)) },
                onAddServer = { navController.navigate(Screen.ServerAdd.route) }
            )
        }
        composable(Screen.Logs.route) {
            LogsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onSplitTunneling = { navController.navigate(Screen.SplitTunneling.route) }
            )
        }
        composable(Screen.Subscriptions.route) {
            SubscriptionScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.SplitTunneling.route) {
            SplitTunnelingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.About.route) {
            AboutScreen(onBack = { navController.popBackStack() })
        }
        composable(
            route = Screen.ServerEdit.route,
            arguments = listOf(navArgument("serverId") { type = NavType.LongType })
        ) {
            ServerEditScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ServerAdd.route) {
            ServerEditScreen(onBack = { navController.popBackStack() })
        }
    }
}
