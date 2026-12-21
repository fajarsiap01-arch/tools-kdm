package com.kdm.tools

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.kdm.tools.ui.screen.*
import com.kdm.tools.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KdmTheme {
                val nav = rememberNavController()
                Scaffold(
                    containerColor = KdmBlack,
                    bottomBar = {
                        NavigationBar(containerColor = KdmSurface) {
                            val items = listOf(
                                Triple("home", "Home", Icons.Default.Home),
                                Triple("profile", "Profile", Icons.Default.Person),
                                Triple("game", "Game Tools", Icons.Default.Build)
                            )
                            val backStack by nav.currentBackStackEntryAsState()
                            val current = backStack?.destination?.route
                            items.forEach { (route, label, icon) ->
                                NavigationBarItem(
                                    selected = current == route,
                                    onClick = { nav.navigate(route) { launchSingleTop = true } },
                                    icon = { Icon(icon, label) },
                                    label = { Text(label) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.surfaceVariant
                                    )
                                )
                            }
                        }
                    }
                ) { pad ->
                    NavHost(nav, startDestination = "home", modifier = Modifier.padding(pad)) {
                        composable("home") { HomeScreen(onNavigate = { nav.navigate(it) }) }
                        composable("profile") { ProfileScreen() }
                        composable("game") { GameToolsScreen() }
                        composable("shizuku") { ShizukuScreen() }
                    }
                }
            }
        }
    }
}