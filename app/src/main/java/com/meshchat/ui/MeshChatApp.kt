package com.meshchat.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.meshchat.ui.screens.radar.RadarScreen
import com.meshchat.ui.screens.chatlist.ChatListScreen
import com.meshchat.ui.screens.shareapp.ShareAppScreen
import com.meshchat.ui.screens.settings.SettingsScreen
import com.meshchat.ui.screens.chat.ChatScreen

sealed class Screen(val route: String, val title: String, val icon: @Composable () -> Unit) {
    object Radar : Screen("radar", "Radar", { Icon(Icons.Default.Sensors, "Radar") })
    object Chats : Screen("chats", "Chats", { Icon(Icons.Default.Chat, "Chats") })
    object Share : Screen("share", "Share", { Icon(Icons.Default.Share, "Share") })
    object Settings : Screen("settings", "Settings", { Icon(Icons.Default.Settings, "Settings") })
    object Chat : Screen("chat/{peerId}", "Chat", { Icon(Icons.Default.Chat, "Chat") })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeshChatApp() {
    val navController = rememberNavController()
    val bottomNavItems = listOf(Screen.Radar, Screen.Chats, Screen.Share, Screen.Settings)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val showBottomBar = bottomNavItems.any { it.route == currentDestination?.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = screen.icon,
                            label = { Text(screen.title) },
                            selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(navController, startDestination = Screen.Radar.route, Modifier.padding(padding)) {
            composable(Screen.Radar.route) { RadarScreen(navController) }
            composable(Screen.Chats.route) { ChatListScreen(navController) }
            composable(Screen.Share.route) { ShareAppScreen() }
            composable(Screen.Settings.route) { SettingsScreen() }
            composable("chat/{peerId}") { backStack ->
                ChatScreen(peerId = backStack.arguments?.getString("peerId") ?: "", navController = navController)
            }
        }
    }
}
