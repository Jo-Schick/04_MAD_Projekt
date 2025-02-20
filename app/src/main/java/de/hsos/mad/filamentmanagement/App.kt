package de.hsos.mad.filamentmanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import de.hsos.mad.filamentmanagement.ui.screen.MainScreen
import de.hsos.mad.filamentmanagement.ui.theme.FilamentManagementTheme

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