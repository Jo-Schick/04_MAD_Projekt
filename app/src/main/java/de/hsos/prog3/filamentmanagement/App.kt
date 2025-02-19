package de.hsos.prog3.filamentmanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.SideEffect
import androidx.core.view.WindowCompat
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import de.hsos.prog3.filamentmanagement.ui.screen.AppNavigation
import de.hsos.prog3.filamentmanagement.ui.theme.FilamentManagementTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            FilamentManagementTheme {
                val systemUiController = rememberSystemUiController()
                val backgroundColor = MaterialTheme.colorScheme.background

                // Statusleiste und Navigationsleiste einfärben
                SideEffect {
                    systemUiController.setSystemBarsColor(color = backgroundColor)
                }

                val navController = rememberNavController()
                AppNavigation(navController)
            }
        }
    }
}