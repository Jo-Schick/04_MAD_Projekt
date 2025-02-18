package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = "Splash") {
        composable("Splash") { SplashScreen(navController) }
        composable("Main") { MainScreen() }
    }
}