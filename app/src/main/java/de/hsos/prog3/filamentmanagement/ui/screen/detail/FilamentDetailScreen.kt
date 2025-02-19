package de.hsos.prog3.filamentmanagement.ui.screen.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import de.hsos.prog3.filamentmanagement.R
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import de.hsos.prog3.filamentmanagement.ui.components.FilamentIcon
import de.hsos.prog3.filamentmanagement.ui.components.VerticalStockBar
import de.hsos.prog3.filamentmanagement.ui.viewmodel.FilamentViewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.ManufacturerViewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.MaterialViewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.RollViewModel

@Composable
fun FilamentDetailScreen(
    navController: NavHostController,
    filamentId: String,
    filamentViewModel: FilamentViewModel = viewModel()
) {
    val filamentIdInt: Int = filamentId.toInt()
    val filament by filamentViewModel.getFilamentById(filamentIdInt).observeAsState(initial = null)

    FilamentDetail(navController, filament)
}

@Composable
fun FilamentDetail(navController: NavHostController, filament: Filament?) {
    if (filament == null) {
        Text("Filament nicht gefunden")
        return
    }

    val filamentViewModel: FilamentViewModel = viewModel()
    val focusManager = LocalFocusManager.current
    var showDialog by remember { mutableStateOf(false) }

    val rollViewModel: RollViewModel = viewModel()
    val roll by rollViewModel.getRollById(filament.rollId).observeAsState(initial = null)

    val manufacturerViewModel: ManufacturerViewModel = viewModel()
    val manufacturer by manufacturerViewModel.getManufacturersById(filament.manufacturerId)
        .observeAsState(initial = null)

    val materialViewModel: MaterialViewModel = viewModel()
    val material by materialViewModel.getMaterialById(filament.materialId)
        .observeAsState(initial = null)

    val weightRemaining =
        filament.weightRemaining.toFloat() / (roll?.fullWeight?.toFloat() ?: 1f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(45.dp)
            .clickable { focusManager.clearFocus() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(8.dp)
        ) {
            Text(
                text = manufacturer?.name ?: "Unknown Manufacturer",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "${material?.type ?: "Unknown"} - ${filament.color}",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(modifier = Modifier.height(34.dp))
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.weight(1f))
                FilamentIcon(Color(android.graphics.Color.parseColor(filament.colorHex)), 200.dp)
                Spacer(modifier = Modifier.weight(1f))
                VerticalStockBar(weightRemaining, barWidth = 30.dp, barHeight = 200.dp)
                Spacer(modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(15.dp))
            Row {
                Column {
                    Text(
                        text = "Düse",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Text(
                        text = "${material?.extrusionTemp} °C",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
                Spacer(modifier = Modifier.padding(40.dp))
                Column {
                    Text(
                        text = "Bett",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Text(
                        text = "${material?.bedTemp} °C",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(15.dp))
            Row {
                Column {
                    Text(
                        text = "Rollengröße",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Text(
                        text = "${roll?.fullWeight} g",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
                Spacer(modifier = Modifier.padding(15.dp))
                Column {
                    Text(
                        text = "Restgewicht",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Text(
                        text = "${filament.weightRemaining} g",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(15.dp))
            UpdateValueScreen(filament, filamentViewModel)
            Spacer(modifier = Modifier.height(25.dp))
            Text(
                text = "Bestell-Link",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
            if(filament.orderLink.isNotEmpty()) {
                Text(buildAnnotatedString {
                    withLink(
                        LinkAnnotation.Url(
                            filament.orderLink,
                            TextLinkStyles(
                                style = SpanStyle(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontSize = 14.sp
                                )
                            )
                        )
                    ) {
                        append(filament.orderLink)
                    }
                })
            }
            Spacer(modifier = Modifier.height(15.dp))
            UpdateLinkScreen(filament, filamentViewModel)
            Spacer(modifier = Modifier.height(15.dp))
            Button(modifier = Modifier.fillMaxWidth(), onClick = {
                showDialog = true
            }) {
                Text("Löschen")
            }
            if (showDialog) {
                AlertDialog(onDismissRequest = {
                    showDialog = false
                },
                    title = { Text("Filament löschen") },
                    text = { Text("Bist du sicher, dass du dieses Filament löschen möchtest?") },
                    confirmButton = {
                        Button(onClick = {
                            showDialog = false
                            filamentViewModel.deleteFilamentById(filament.id)
                            navController.navigate("Filament")
                        }) { Text("Ja, löschen") }
                    },
                    dismissButton = {
                        Button(onClick = { showDialog = false }
                        ) { Text("Abbrechen") }
                    })
            }
        }
    }
}

@Composable
private fun UpdateValueScreen(filament: Filament?, filamentViewModel: FilamentViewModel) {
    var inputWeight by remember { mutableStateOf("") }
    var calculatedWeight by remember { mutableStateOf(0) }

    val rollViewModel: RollViewModel = viewModel()
    val roll by rollViewModel.getRollById(filament?.rollId ?: 0).observeAsState(initial = null)


    Row(
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center
    ) {
        TextField(
            value = inputWeight,
            onValueChange = { input ->
                if (input.all { it.isDigit() || it == '.' || it == ',' }) {
                    inputWeight = input.replace(',', '.')

                    val scaleWeight = inputWeight.toDoubleOrNull() ?: 0.0
                    val emptyWeight = roll?.emptyWeight ?: 0

                    calculatedWeight = (scaleWeight - emptyWeight).toInt().coerceAtLeast(0)
                }
            },
            label = {
                Text(
                    text = "Waagengewicht eingeben", style = MaterialTheme.typography.labelLarge
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Button(onClick = {
            if (calculatedWeight > 0 && filament != null) {
                filament.id.let {
                    filamentViewModel.updateRemainingWeight(
                        it, calculatedWeight
                    )
                }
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
private fun UpdateLinkScreen(filament: Filament?, filamentViewModel: FilamentViewModel) {
    var text by remember { mutableStateOf("") }

    Row(
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center
    ) {
        TextField(value = text, onValueChange = { text = it }, label = {
            Text(
                text = "Link aktualisieren", style = MaterialTheme.typography.labelLarge
            )
        }, modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Button(onClick = {
            if (text.isNotEmpty() && filament != null) {
                filament.id.let { filamentViewModel.updateOrderLink(it, text) }
            }
        }) {
            Image(
                painter = painterResource(id = R.drawable.check_button),
                contentDescription = "Add",
            )
        }
    }
}