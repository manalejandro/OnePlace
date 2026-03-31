package com.manalejandro.oneplace.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.manalejandro.oneplace.R
import com.manalejandro.oneplace.ui.screens.DetailScreen
import com.manalejandro.oneplace.ui.screens.HistoryScreen
import com.manalejandro.oneplace.ui.screens.HomeScreen
import com.manalejandro.oneplace.ui.screens.SettingsScreen
import com.manalejandro.oneplace.ui.viewmodel.HistoryViewModel
import com.manalejandro.oneplace.ui.viewmodel.HomeViewModel
import com.manalejandro.oneplace.ui.viewmodel.SettingsViewModel

private data class BottomNavItem(
    val screen: Screen,
    val labelRes: Int,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun AppNavGraph(onRestartActivity: () -> Unit, onExitApp: () -> Unit) {
    val navController: NavHostController = rememberNavController()

    val homeVm: HomeViewModel = viewModel()
    val historyVm: HistoryViewModel = viewModel()
    val settingsVm: SettingsViewModel = viewModel()

    val bottomItems = listOf(
        BottomNavItem(Screen.Home, R.string.nav_home, Icons.Default.Home),
        BottomNavItem(Screen.History, R.string.nav_history, Icons.Default.History),
        BottomNavItem(Screen.Settings, R.string.nav_settings, Icons.Default.Settings)
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in bottomItems.map { it.screen.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    val currentDest = navBackStackEntry?.destination
                    bottomItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = stringResource(item.labelRes)) },
                            label = { Text(stringResource(item.labelRes)) },
                            selected = currentDest?.hierarchy?.any { it.route == item.screen.route } == true,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    viewModel = homeVm,
                    onExitApp = onExitApp
                )
            }
            composable(Screen.History.route) {
                HistoryScreen(
                    viewModel = historyVm,
                    onNavigateToDetail = { id ->
                        navController.navigate(Screen.Detail.createRoute(id))
                    }
                )
            }
            composable(Screen.Settings.route) {
                SettingsScreen(
                    viewModel = settingsVm,
                    onLanguageChanged = onRestartActivity
                )
            }
            composable(
                route = Screen.Detail.route,
                arguments = listOf(navArgument("locationId") { type = NavType.LongType })
            ) { backStack ->
                val locationId = backStack.arguments?.getLong("locationId") ?: return@composable
                DetailScreen(
                    locationId = locationId,
                    historyViewModel = historyVm,
                    settingsViewModel = settingsVm,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

