package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import de.hsos.prog3.filamentmanagement.R
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import de.hsos.prog3.filamentmanagement.ui.components.FilamentIcon
import de.hsos.prog3.filamentmanagement.ui.components.VerticalStockBar
import de.hsos.prog3.filamentmanagement.ui.theme.FrameColor
import de.hsos.prog3.filamentmanagement.ui.viewmodel.FilamentViewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.ManufacturerViewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.MaterialViewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.RollViewModel

@Composable
fun FilamentScreen(
    navController: NavHostController,
    filamentViewModel: FilamentViewModel = viewModel()
) {
    val filaments by filamentViewModel.allFilaments.observeAsState(emptyList())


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
                text = "Filament",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        if (filaments.isEmpty()) {
            Column(
                modifier =  Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement =  Arrangement.Center,
                horizontalAlignment =  Alignment.CenterHorizontally
            ) {
                Text("Keine Filamente vorhanden")
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement =  Arrangement.Center,
                horizontalAlignment =  Alignment.CenterHorizontally
            ) {
                Text("Lege neue Filamente an!")
                Text("Tippe einfach auf das +")
            }
        } else {

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 16.dp)
                    .padding(bottom = 8.dp)
                    .padding(start = 8.dp)
                    .padding(end = 8.dp),
                contentPadding = PaddingValues(8.dp),
                horizontalArrangement = Arrangement.spacedBy(30.dp),
                verticalArrangement = Arrangement.spacedBy(30.dp)
            ) {
                items(filaments) { filament ->
                    FilamentCard(navController, filament)
                }
            }
        }
    }
    FloatingAddButtonScreen(navController)
    FloatingEditButtonScreen(navController)
}

@Composable
private fun FilamentCard(navController: NavHostController, filament: Filament) {
    val rollViewModel: RollViewModel = viewModel()
    val roll by rollViewModel.getRollById(filament.rollId).observeAsState()

    val manufacturerViewModel: ManufacturerViewModel = viewModel()
    val manufacturer by manufacturerViewModel.getManufacturersById(filament.manufacturerId)
        .observeAsState()

    val materialViewModel: MaterialViewModel = viewModel()
    val material by materialViewModel.getMaterialById(filament.materialId).observeAsState()

    val weightRemaining = filament.weightRemaining.toFloat() / (roll?.fullWeight?.toFloat() ?: 1f)


    OutlinedCard(
        onClick = { navController.navigate("FilamentDetail/${filament.id}") },
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 3.dp, color = FrameColor, shape = RoundedCornerShape(6.dp)),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            manufacturer?.let {
                Text(
                    text = manufacturer?.name ?: "Unknown Manufacturer",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "${material?.type ?: "Unknown"} - ${filament.diameter} mm",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
            //Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = filament.color,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.weight(1f))
                FilamentIcon(Color(android.graphics.Color.parseColor(filament.colorHex)), 100.dp)
                Spacer(modifier = Modifier.weight(1f))
                VerticalStockBar(weightRemaining, barWidth = 20.dp, barHeight = 100.dp)
                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun FloatingAddButtonScreen(navController: NavHostController) {
    Box(modifier = Modifier.fillMaxSize()) {
        FloatingActionButton(
            onClick = { navController.navigate("addFilament") },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.add_button),
                contentDescription = "Add",
            )
        }
    }
}

@Composable
private fun FloatingEditButtonScreen(navController: NavHostController) {
    Box(modifier = Modifier.fillMaxSize()) {
        FloatingActionButton(
            onClick = { navController.navigate("settings") },
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.edit_button),
                contentDescription = "Add",
            )
        }
    }
}