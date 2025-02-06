package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.MaterialViewModel

@Composable
fun MaterialScreen(viewModel: MaterialViewModel = viewModel()) {
    val materials by viewModel.allMaterials.observeAsState(initial = emptyList())

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Material List")
        materials.forEach { material ->
            Text(text = "${material.type} - Density: ${material.density} g/cm³")
        }
    }
}
