package de.hsos.prog3.filamentmanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import de.hsos.prog3.filamentmanagement.ui.screen.MainScreen
import de.hsos.prog3.filamentmanagement.ui.theme.FilamentManagementTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FilamentManagementTheme {
                MainScreen()
            }
        }
    }
}