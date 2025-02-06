package de.hsos.prog3.filamentmanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import de.hsos.prog3.filamentmanagement.data.local.entity.User
import de.hsos.prog3.filamentmanagement.ui.screen.FilamentScreen
import de.hsos.prog3.filamentmanagement.ui.screen.MainScreen
import de.hsos.prog3.filamentmanagement.ui.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MainScreen() }
    }
}