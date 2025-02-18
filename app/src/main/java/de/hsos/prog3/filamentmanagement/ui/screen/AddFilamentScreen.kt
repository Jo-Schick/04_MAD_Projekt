package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import de.hsos.prog3.filamentmanagement.R
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import de.hsos.prog3.filamentmanagement.ui.components.ColorPicker
import de.hsos.prog3.filamentmanagement.ui.components.DropdownSelector
import de.hsos.prog3.filamentmanagement.ui.viewmodel.SharedViewModel
import de.hsos.prog3.filamentmanagement.utils.toHex

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddFilamentScreen(navController: NavHostController) {
    val context = LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val viewModel = remember { SharedViewModel(db) }
    val coroutineScope = rememberCoroutineScope()

    val manufacturers by viewModel.manufacturers.observeAsState(emptyList())
    val materials by viewModel.materials.observeAsState(emptyList())

    val materialOptions = listOf("Neues Material") + materials.map { it.type }
    val manufacturerOptions = listOf("Neuer Hersteller") + manufacturers.map { it.name }
    var selectedManufacturer by remember { mutableStateOf<String?>(null) }
    var selectedMaterial by remember { mutableStateOf<String?>(null) }
    var isNewMaterial by remember { mutableStateOf(false) }
    var isNewManufacturer by remember { mutableStateOf(false) }

    //Felder für neuen Hersteller
    var newManufacturerName by remember { mutableStateOf("") }

    // Felder für neues Material
    var newMaterialType by remember { mutableStateOf("") }
    var newMaterialDensity by remember { mutableStateOf("") }
    var newMaterialExtrusionTemp by remember { mutableStateOf("") }
    var newMaterialBedTemp by remember { mutableStateOf("") }

    // Farbe & Farb-Picker
    var color by remember { mutableStateOf("") }
    var selectedColor by remember { mutableStateOf(Color.Red) }
    var isColorPickerActive by remember { mutableStateOf(true) }

    // Rollengröße
    val rollSizes = listOf("500g", "750g", "1000g")
    var selectedRollSize by remember { mutableStateOf(rollSizes[0]) }

    // Bestelllink
    var orderLink by remember { mutableStateOf("") }

    LaunchedEffect(manufacturers, materials) {
        if (manufacturers.isNotEmpty() && selectedManufacturer == null) {
            selectedManufacturer = manufacturers[0]
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.logo_filament),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(75.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Neues Filament",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Column(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(25.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF232323))
                    .padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Hersteller")
                DropdownSelector(
                    items = manufacturerOptions,
                    selectedItem = selectedManufacturer ?: "",
                    onItemSelected = { name ->
                        selectedManufacturer = name
                        isNewManufacturer = name == "Neuer Hersteller"
                    }
                )

                if (isNewManufacturer) {
                    OutlinedTextField(
                        value = newManufacturerName,
                        onValueChange = { newManufacturerName = it },
                        placeholder = { Text("Hersteller-Name") })
                }

            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF232323))
                    .padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Material")
                DropdownSelector(
                    items = materialOptions,
                    selectedItem = selectedMaterial ?: "",
                    onItemSelected = { type ->
                        selectedMaterial = type
                        isNewMaterial = type == "Neues Material"
                    }
                )

                if (isNewMaterial) {
                    OutlinedTextField(
                        value = newMaterialType,
                        onValueChange = { newMaterialType = it },
                        placeholder = { Text("Material-Typ (z. B. PLA)") })
                    OutlinedTextField(
                        value = newMaterialDensity,
                        onValueChange = { newMaterialDensity = it },
                        placeholder = { Text("Dichte (g/cm³)") })
                    OutlinedTextField(
                        value = newMaterialExtrusionTemp,
                        onValueChange = { newMaterialExtrusionTemp = it },
                        placeholder = { Text("Extrusionstemperatur (°C)") })
                    OutlinedTextField(
                        value = newMaterialBedTemp,
                        onValueChange = { newMaterialBedTemp = it },
                        placeholder = { Text("Betttemperatur (°C)") })
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF232323))
                    .padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Farbe")
                OutlinedTextField(
                    value = color,
                    onValueChange = { color = it },
                    placeholder = { Text("Bitte angeben") }
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF232323))
                    .padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Rollengröße")
                DropdownSelector(
                    items = rollSizes,
                    selectedItem = selectedRollSize,
                    onItemSelected = { selectedRollSize = it }
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF232323))
                    .padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Icon Farbe")

                if (isColorPickerActive) {
                    ColorPicker(
                        selectedColor = selectedColor,
                        onColorSelected = { selectedColor = it },
                        onPickerActive = { isColorPickerActive = it }
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF232323))
                    .padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Link")
                TextField(
                    value = orderLink,
                    onValueChange = { orderLink = it },
                    label = {
                        Text(
                            text = "Bestelllink",
                            style = MaterialTheme.typography.labelLarge
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                )
            }

            Button(
                onClick = {
                    val manufacturer = if (isNewManufacturer) {
                        Manufacturer(
                            id = 0,
                            name = newManufacturerName
                        )
                    } else null

                    val material = if (isNewMaterial) {
                        Material(
                            id = 0,
                            type = newMaterialType,
                            density = newMaterialDensity.toDoubleOrNull() ?: 0.0,
                            extrusionTemp = newMaterialExtrusionTemp.toIntOrNull(),
                            bedTemp = newMaterialBedTemp.toIntOrNull(),
                            notes = ""
                        )
                    } else null

                    viewModel.saveFilament(
                        manufacturer = selectedManufacturer,
                        material = selectedMaterial,
                        color = color,
                        colorHex = selectedColor.toHex(),
                        isNewManufacturer = isNewManufacturer,
                        newManufacturer = manufacturer,
                        isNewMaterial = isNewMaterial,
                        newMaterial = material,
                        orderLink = orderLink
                    )
                    navController.navigate("Filament")
                }
            ) {
                Text("Speichern")
            }
        }
    }
}