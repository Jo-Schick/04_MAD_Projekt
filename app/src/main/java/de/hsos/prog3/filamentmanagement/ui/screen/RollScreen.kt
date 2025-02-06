package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.RollViewModel

@Composable
fun RollScreen(viewModel: RollViewModel = viewModel()) {
    val rolls by viewModel.allRolls.observeAsState(initial = emptyList())

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Roll List")
        rolls.forEach { roll ->
            Text(text = "Roll ID: ${roll.id} - Weight: ${roll.weightRemaining}g")
        }
    }
}
