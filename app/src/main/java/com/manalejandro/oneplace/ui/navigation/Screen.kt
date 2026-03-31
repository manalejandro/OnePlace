package com.manalejandro.oneplace.ui.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object History : Screen("history")
    data object Settings : Screen("settings")
    data object Detail : Screen("detail/{locationId}") {
        fun createRoute(id: Long) = "detail/$id"
    }
}

