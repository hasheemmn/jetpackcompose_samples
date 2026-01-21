package com.oges.myapplication.ui.nav_graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.oges.myapplication.ui.presentation.ContactScreen
import com.oges.myapplication.ui.presentation.HomeScreen
import com.oges.myapplication.ui.presentation.SplashScreen

@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        composable(Screen.Home.route) {
            HomeScreen()
        }
        composable(Screen.Contact.route) {
            ContactScreen()
        }
    }
}
