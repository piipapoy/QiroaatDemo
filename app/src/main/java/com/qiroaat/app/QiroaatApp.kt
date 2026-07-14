package com.qiroaat.app

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.qiroaat.app.core.components.BottomNavItem
import com.qiroaat.app.core.components.QiroaatBottomBar
import com.qiroaat.app.navigation.QiroaatNavGraph
import com.qiroaat.app.navigation.Screen

@Composable
fun QiroaatApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar = currentRoute in Screen.bottomNavRoutes

    val bottomNavItems = listOf(
        BottomNavItem("Beranda", "home", Screen.Home.route),
        BottomNavItem("Riwayat", "history", Screen.History.route),
        BottomNavItem("Atur", "settings", Screen.Settings.route)
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                QiroaatBottomBar(
                    items = bottomNavItems,
                    currentRoute = currentRoute,
                    onItemClick = { route ->
                        if (route != currentRoute) {
                            navController.navigate(route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            QiroaatNavGraph(navController = navController)
        }
    }
}
