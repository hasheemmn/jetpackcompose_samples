package com.oges.myapplication.ui.nav_graph

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Contact : Screen("contact")
}
