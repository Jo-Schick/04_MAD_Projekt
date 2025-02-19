package de.hsos.prog3.filamentmanagement.ui.screen.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import de.hsos.prog3.filamentmanagement.R
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import de.hsos.prog3.filamentmanagement.ui.viewmodel.MaterialViewModel

@Composable
fun MaterialDetailScreen(
    materialId: String,
    materialViewModel: MaterialViewModel = viewModel()
) {
    val materialIdInt: Int = materialId.toInt()
    val material by materialViewModel.getMaterialById(materialIdInt).observeAsState(initial = null)

    MaterialDetail(material)
}

@Composable
private fun MaterialDetail(material: Material?) {
    if (material == null) {
        Text("Hersteller nicht gefunden")
        return
    }

    val materialViewModel: MaterialViewModel = viewModel()
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(5.dp)
            .clickable { focusManager.clearFocus() }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = material.type,
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Column(
            modifier = Modifier
                .padding(10.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(25.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF232323))
                    .padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                UpdateType(material, materialViewModel)
                UpdateDensity(material, materialViewModel)
                UpdateExtrusionTemp(material, materialViewModel)
                UpdateBedTemp(material, materialViewModel)
            }
        }
    }
}

@Composable
private fun UpdateType(material: Material, materialViewModel: MaterialViewModel) {
    var text by remember { mutableStateOf(material.type) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        TextField(value = text, onValueChange = { text = it }, label = {
            Text(
                text = "Link aktualisieren", style = MaterialTheme.typography.labelLarge
            )
        }, modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Button(onClick = {
            if (text.isNotEmpty()) {
                material.id.let { materialViewModel.updateType(it, text) }
            }
        }) {
            Image(
                painter = painterResource(id = R.drawable.check_button),
                contentDescription = "Add",
            )
        }
    }
}

@Composable
private fun UpdateDensity(material: Material, materialViewModel: MaterialViewModel) {
    var text by remember { mutableStateOf(material.density.toString()) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        TextField(
            value = text,
            onValueChange = { input ->
                if (input.all { it.isDigit() || it == '.' || it == ',' }) {
                    text = input.replace(',', '.')  // Komma zu Punkt für Double-Werte
                }
            },
            label = { Text("Dichte aktualisieren", style = MaterialTheme.typography.labelLarge) },
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Button(onClick = {
            val newDensity = text.toDoubleOrNull()
            if (newDensity != null) {
                materialViewModel.updateDensity(material.id, newDensity)
            }
        }) {
            Image(
                painter = painterResource(id = R.drawable.check_button),
                contentDescription = "Bestätigen",
            )
        }
    }
}

@Composable
private fun UpdateExtrusionTemp(material: Material?, materialViewModel: MaterialViewModel) {
    var text by remember { mutableStateOf(material?.extrusionTemp?.toString() ?: "") }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        TextField(
            value = text,
            onValueChange = { input ->
                if (input.all { it.isDigit() }) {
                    text = input
                }
            },
            label = {
                Text(
                    "Extrusion-Temp aktualisieren",
                    style = MaterialTheme.typography.labelLarge
                )
            },
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Button(onClick = {
            val newTemp = text.toIntOrNull()
            if (newTemp != null && material != null) {
                materialViewModel.updateExtrusionTemp(material.id, newTemp)
            }
        }) {
            Image(
                painter = painterResource(id = R.drawable.check_button),
                contentDescription = "Bestätigen",
            )
        }
    }
}

@Composable
private fun UpdateBedTemp(material: Material?, materialViewModel: MaterialViewModel) {
    var text by remember { mutableStateOf(material?.bedTemp?.toString() ?: "") }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        TextField(
            value = text,
            onValueChange = { input ->
                if (input.all { it.isDigit() }) {
                    text = input
                }
            },
            label = {
                Text(
                    "Bett-Temp aktualisieren",
                    style = MaterialTheme.typography.labelLarge
                )
            },
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Button(onClick = {
            val newTemp = text.toIntOrNull()
            if (newTemp != null && material != null) {
                materialViewModel.updateBedTemp(material.id, newTemp)
            }
        }) {
            Image(
                painter = painterResource(id = R.drawable.check_button),
                contentDescription = "Bestätigen",
            )
        }
    }
}
