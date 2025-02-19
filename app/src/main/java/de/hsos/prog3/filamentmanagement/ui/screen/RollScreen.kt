package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import de.hsos.prog3.filamentmanagement.ui.viewmodel.RollViewModel

@Composable
fun RollScreen(navController: NavHostController, rollViewModel: RollViewModel = viewModel()) {
    val rolls by rollViewModel.allRolls.observeAsState(emptyList())

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Roll List")
        rolls.forEach { roll ->
            Text(text = roll.name)
        }
    }
}