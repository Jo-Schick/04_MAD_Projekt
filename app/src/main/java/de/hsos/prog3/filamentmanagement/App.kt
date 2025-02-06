package de.hsos.prog3.filamentmanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.repository.UserRepository
import de.hsos.prog3.filamentmanagement.ui.screen.FilamentScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(this)
        val repository = UserRepository(database.userDao())

        setContent {
            FilamentScreen(repository)
        }
    }
}

