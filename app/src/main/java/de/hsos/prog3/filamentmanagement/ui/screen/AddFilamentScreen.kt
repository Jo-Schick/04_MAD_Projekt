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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import de.hsos.prog3.filamentmanagement.ui.components.ColorPicker
import de.hsos.prog3.filamentmanagement.ui.components.DropdownSelector
import de.hsos.prog3.filamentmanagement.ui.viewmodel.SharedViewModel
import de.hsos.prog3.filamentmanagement.utils.toHex

@Composable
fun AddFilamentScreen(navController: NavHostController) {
    val context = LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val viewModel = remember { SharedViewModel(db) }
//    val coroutineScope = rememberCoroutineScope()

    val manufacturers by viewModel.manufacturers.observeAsState(emptyList())
    val materials by viewModel.materials.observeAsState(emptyList())
    val rolls by viewModel.rolls.observeAsState(emptyList())

    val materialOptions = listOf("Neues Material") + materials.map { it.type }
    val manufacturerOptions = listOf("Neuer Hersteller") + manufacturers.map { it.name }
    val rollOptions = listOf("Neue Rolle") + rolls.map { it.name }

    var selectedManufacturer by remember { mutableStateOf<String?>(null) }
    var selectedMaterial by remember { mutableStateOf<String?>(null) }
    var selectedRoll by remember { mutableStateOf<String?>(null) }

    var isNewMaterial by remember { mutableStateOf(false) }
    var isNewManufacturer by remember { mutableStateOf(false) }
    var isNewRoll by remember { mutableStateOf(false) }

    var newManufacturerName by remember { mutableStateOf("") }

    var newMaterialType by remember { mutableStateOf("") }
    var newMaterialDensity by remember { mutableStateOf("") }
    var newMaterialExtrusionTemp by remember { mutableStateOf("") }
    var newMaterialBedTemp by remember { mutableStateOf("") }

    var newRollName by remember { mutableStateOf("") }
    var newRollWeightOriginal by remember { mutableIntStateOf(0) }
    var newRollWeightRemaining by remember { mutableIntStateOf(0) }
    var newRollEmptyWeight by remember { mutableIntStateOf(0) }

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
            selectedManufacturer = manufacturers[0].toString()
        }
    }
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
                    CustomTextField(
                        value = newManufacturerName,
                        onValueChange = { newManufacturerName = it },
                        placeholder = "Hersteller-Name"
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
                    CustomTextField(
                        value = newMaterialType,
                        onValueChange = { newMaterialType = it },
                        placeholder = "Material-Typ (z. B. PLA)"
                    )
                    CustomTextField(
                        value = newMaterialDensity,
                        onValueChange = { newMaterialDensity = it },
                        placeholder = "Dichte (g/cm³)"
                    )
                    CustomTextField(
                        value = newMaterialExtrusionTemp,
                        onValueChange = { newMaterialExtrusionTemp = it },
                        placeholder = "Extrusionstemperatur (°C)"
                    )
                    CustomTextField(
                        value = newMaterialBedTemp,
                        onValueChange = { newMaterialBedTemp = it },
                        placeholder = "Betttemperatur (°C)"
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
                Text("Farbe")
                CustomTextField(
                    value = color,
                    onValueChange = { color = it },
                    placeholder = "Bitte angeben"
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
                Text("Rolle")
                DropdownSelector(
                    items = rollOptions,
                    selectedItem = selectedRoll ?: "",
                    onItemSelected = { name ->
                        selectedRoll = name
                        isNewRoll = name == "Neue Rolle"
                    }
                )

                if (isNewRoll) {
                    CustomTextField(
                        value = newRollName,
                        onValueChange = { newRollName = it },
                        placeholder = "Name (z.B. M4P 750g)"
                    )
                    CustomTextField(
                        value = if (newRollWeightOriginal == 0) "" else newRollWeightOriginal.toString(),
                        onValueChange = { newRollWeightOriginal = it.toIntOrNull() ?: 0 },
                        placeholder = "Größe (g)"
                    )
                    CustomTextField(
                        value = if (newRollEmptyWeight == 0) "" else newRollEmptyWeight.toString(),
                        onValueChange = { newRollEmptyWeight = it.toIntOrNull() ?: 0 },
                        placeholder = "Leergewicht (g)"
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
                Text("Icon Farbe")

                if (isColorPickerActive) {
                    ColorPicker(
                        selectedColor = selectedColor,
                        onColorSelected = { selectedColor = it }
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

                    val roll = if (isNewRoll) {
                        Roll(
                            id = 0,
                            name = newRollName,
                            weightRemaining = newRollWeightRemaining,
                            emptyWeight = newRollEmptyWeight,
                            weightOriginal = newRollWeightOriginal
                        )
                    } else null

                    viewModel.saveFilament(
                        manufacturer = selectedManufacturer,
                        material = selectedMaterial,
                        roll = selectedRoll,
                        color = color,
                        colorHex = selectedColor.toHex(),
                        isNewManufacturer = isNewManufacturer,
                        newManufacturer = manufacturer,
                        isNewMaterial = isNewMaterial,
                        newMaterial = material,
                        newRoll = roll,
                        isNewRoll = isNewRoll,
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


@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFF454545)),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color(0xFF555555),
            unfocusedIndicatorColor = Color(0xFF999999)
        ),
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder) }
    )
}

