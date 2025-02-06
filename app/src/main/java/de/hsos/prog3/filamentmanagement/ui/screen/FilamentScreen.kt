package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.FilamentViewModel

@Composable
fun FilamentScreen(viewModel: FilamentViewModel = viewModel()) {
    val filaments by viewModel.allFilaments.observeAsState(initial = emptyList())

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Filament List")
        filaments.forEach { filament ->
            Text(text = "${filament.color} - ${filament.diameter}mm")
        }
    }
}
