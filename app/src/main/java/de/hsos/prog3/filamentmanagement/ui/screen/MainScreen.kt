package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import de.hsos.prog3.filamentmanagement.ui.screen.add.AddFilamentScreen
import de.hsos.prog3.filamentmanagement.ui.screen.detail.FilamentDetailScreen
import de.hsos.prog3.filamentmanagement.ui.screen.detail.ManufacturerDetailScreen
import de.hsos.prog3.filamentmanagement.ui.screen.detail.MaterialDetailScreen
import de.hsos.prog3.filamentmanagement.ui.screen.detail.RollDetailScreen
import de.hsos.prog3.filamentmanagement.ui.screen.settings.SettingsScreen
import de.hsos.prog3.filamentmanagement.ui.theme.DarkGrayBackground
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val systemUiController = rememberSystemUiController()

    SideEffect {
        systemUiController.setStatusBarColor(DarkGrayBackground, darkIcons = false)
        systemUiController.setNavigationBarColor(DarkGrayBackground, darkIcons = false)
    }

    val navController = rememberNavController()
    val currentDestination = navController.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    if (currentDestination != "Main" && currentDestination != "Splash" && currentDestination != "Filament") {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Zurück",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                },
                modifier = Modifier.size(25.dp)
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            NavigationGraph(navController)
        }
    }
}

@Composable
fun NavigationGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "Splash") {
        composable("Splash") { SplashScreen(navController) }
        composable("Filament") { FilamentScreen(navController) }
        composable("Manufacturer") { ManufacturerScreen(navController) }
        composable("Material") { MaterialScreen(navController) }
        composable("Roll") { RollScreen(navController) }
        composable("addFilament") { AddFilamentScreen(navController) }
        composable("Settings") { SettingsScreen(navController) }
        composable("FilamentDetail/{filamentId}") { backStackEntry ->
            val filamentId = backStackEntry.arguments?.getString("filamentId") ?: "Unknown"
            FilamentDetailScreen(navController, filamentId)
        }
        composable("ManufacturerDetail/{manufacturerId}") { backStackEntry ->
            val manufacturerId = backStackEntry.arguments?.getString("manufacturerId") ?: "Unknown"
            ManufacturerDetailScreen(navController, manufacturerId)
        }
        composable("RollDetail/{rollId}") { backStackEntry ->
            val rollId = backStackEntry.arguments?.getString("rollId") ?: "Unknown"
            RollDetailScreen(navController, rollId)
        }
        composable("MaterialDetail/{materialId}") { backStackEntry ->
            val materialId = backStackEntry.arguments?.getString("materialId") ?: "Unknown"
            MaterialDetailScreen(materialId)
        }
    }
}