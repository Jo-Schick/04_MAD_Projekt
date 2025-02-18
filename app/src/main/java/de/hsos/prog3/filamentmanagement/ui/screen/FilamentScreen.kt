package de.hsos.prog3.filamentmanagement.ui.screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import de.hsos.prog3.filamentmanagement.R
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import de.hsos.prog3.filamentmanagement.ui.theme.FrameColor
import de.hsos.prog3.filamentmanagement.ui.theme.SecondaryColor
import de.hsos.prog3.filamentmanagement.ui.viewmodel.FilamentViewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.ManufacturerViewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.MaterialViewModel
import de.hsos.prog3.filamentmanagement.ui.viewmodel.RollViewModel

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FilamentGridScreen(navController: NavHostController, filamentViewModel: FilamentViewModel = viewModel()) {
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
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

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

    FloatingButtonScreen(navController)
}

@Composable
fun FilamentCard(navController: NavHostController, filament: Filament) {
    val rollViewModel: RollViewModel = viewModel()
    val roll by rollViewModel.getRollByFilamentId(filament.id).observeAsState(initial = null)

    val manufacturerViewModel: ManufacturerViewModel = viewModel()
    val manufacturer by manufacturerViewModel.getManufacturersById(filament.manufacturerId)
        .observeAsState(initial = null)

    val materialViewModel: MaterialViewModel = viewModel()
    val material by materialViewModel.getMaterial(filament.materialId)
        .observeAsState(initial = null)

    val weightRemaining = (roll?.weightRemaining?.toFloat() ?: 1f) / (roll?.weightOriginal?.toFloat() ?: 1f)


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
fun FilamentIcon(filamentColor: Color, size: Dp) {
    val vector = rememberVectorPainter(
        ImageVector.Builder(
            name = "filament",
            defaultWidth = 100.dp,
            defaultHeight = 100.dp,
            viewportWidth = 100f,
            viewportHeight = 100f
        ).apply {
            addPath(
                pathData = PathParser().parsePathString("M0,11.34C0,13.59 1.5,16.42 3.54,17.27C8.36,19.28 18.66,22.19 37.83,22.13C56.63,22.19 67.14,19.21 72.08,17.2C74.12,16.37 75.66,13.59 75.66,11.34V6.55C75.66,6.04 75.56,5.61 75.41,5.23C75.41,5.22 75.42,5.22 75.42,5.21C75.42,2.33 58.59,0 37.83,0C17.07,-0 0.24,2.33 0.24,5.21C0.24,5.22 0.24,5.23 0.24,5.23C0.09,5.61 0,6.04 0,6.55V11.34L0,11.34ZM37.83,3.48C45.44,3.48 51.6,4.73 51.6,6.25C51.6,7.78 45.44,9.02 37.83,9.02C30.22,9.02 24.05,7.78 24.05,6.25C24.05,4.73 30.22,3.48 37.83,3.48Z")
                    .toNodes(),
                fill = SolidColor(Color.Black)
            )
            addPath(
                pathData = PathParser().parsePathString("M75.66,89.2V84.42C75.66,82.17 74.06,81.17 72,81.97C66.69,84.01 55.5,87.28 37.83,87.57C20.16,87.28 8.97,84.01 3.66,81.97C1.6,81.17 0,82.17 0,84.42V89.2C0,91.45 1.5,94.28 3.54,95.13C8.36,97.14 18.66,100.05 37.83,100C56.63,100.05 67.14,97.07 72.08,95.06C74.13,94.23 75.66,91.45 75.66,89.2Z")
                    .toNodes(),
                fill = SolidColor(Color.Black)
            )
            addPath(
                pathData = PathParser().parsePathString("M72.42,25.4C71.66,23.29 69.37,22.22 67.31,22.99C67.22,23.03 57.93,26.42 38.55,26.53C21.48,26.62 8.46,22.26 8.24,22.19C6.15,21.47 3.89,22.61 3.19,24.75C2.48,26.88 3.6,29.19 5.69,29.91C6.26,30.11 19.73,34.69 37.99,34.69C38.19,34.69 38.39,34.69 38.6,34.69C59.6,34.57 69.67,30.79 70.09,30.63C72.15,29.84 73.18,27.5 72.42,25.4Z")
                    .toNodes(),
                fill = SolidColor(filamentColor)
            )
            addPath(
                pathData = PathParser().parsePathString("M72.42,37C71.66,34.89 69.37,33.82 67.31,34.59C67.22,34.63 57.93,38.02 38.55,38.13C21.48,38.22 8.46,33.86 8.24,33.79C6.15,33.07 3.89,34.21 3.19,36.35C2.48,38.48 3.6,40.79 5.69,41.51C6.26,41.71 19.73,46.29 37.99,46.29C38.19,46.29 38.39,46.29 38.6,46.29C59.6,46.17 69.67,42.39 70.09,42.23C72.15,41.44 73.18,39.1 72.42,37Z")
                    .toNodes(),
                fill = SolidColor(filamentColor)
            )
            addPath(
                pathData = PathParser().parsePathString("M67.31,46.19C67.21,46.22 57.93,49.62 38.55,49.73C21.44,49.75 8.46,45.46 8.24,45.38C6.15,44.66 3.89,45.81 3.19,47.94C2.48,50.07 3.6,52.39 5.69,53.1C6.26,53.31 19.73,57.88 37.98,57.88C38.19,57.88 38.39,57.88 38.6,57.88C59.6,57.76 69.67,53.99 70.09,53.82C72.14,53.03 73.18,50.7 72.42,48.59C71.66,46.49 69.37,45.42 67.31,46.19Z")
                    .toNodes(),
                fill = SolidColor(filamentColor)
            )
            addPath(
                pathData = PathParser().parsePathString("M5.69,77.56C6.26,77.76 19.73,82.33 37.99,82.33C38.19,82.33 38.39,82.33 38.6,82.33C59.6,82.21 69.67,78.44 70.1,78.28C72.15,77.49 73.18,75.15 72.42,73.05C71.66,70.94 69.37,69.87 67.31,70.64C67.22,70.67 57.93,74.07 38.56,74.18C38.37,74.18 38.19,74.18 38,74.18C21.17,74.18 8.46,69.91 8.24,69.83C6.15,69.11 3.89,70.26 3.19,72.39C2.49,74.53 3.61,76.84 5.69,77.56Z")
                    .toNodes(),
                fill = SolidColor(filamentColor)
            )
            addPath(
                pathData = PathParser().parsePathString("M80.26,81.54C80.77,92.37 92.91,98.65 94.29,99.33C94.85,99.61 95.44,99.73 96.01,99.73C97.49,99.73 98.91,98.89 99.6,97.43C100.56,95.41 99.73,92.97 97.75,91.99C95.18,90.71 88.46,86.26 88.22,81.15C87.24,60.48 75.9,57.37 69.23,57.36C69.23,57.36 69.23,57.36 69.23,57.36C68.67,57.36 68.13,57.49 67.65,57.7C67.53,57.73 67.42,57.74 67.31,57.79C67.22,57.82 57.93,61.22 38.55,61.33C21.44,61.51 8.46,57.06 8.24,56.98C6.15,56.26 3.89,57.41 3.19,59.54C2.48,61.67 3.6,63.99 5.69,64.7C6.26,64.9 19.73,69.48 37.98,69.48C38.19,69.48 38.39,69.48 38.6,69.48C58.03,69.37 68.09,66.13 69.82,65.52C72.8,65.6 79.55,66.63 80.26,81.54Z")
                    .toNodes(),
                fill = SolidColor(filamentColor)
            )
        }.build()
    )

    Image(
        painter = vector,
        contentDescription = "Filament Icon",
        modifier = Modifier.size(size)
    )
}

@Composable
fun VerticalStockBar(
    stockPercentage: Float,
    modifier: Modifier = Modifier,
    barWidth: Dp = 20.dp,
    barHeight: Dp = 100.dp
) {
    Box(
        modifier = modifier
            .width(barWidth)
            .height(barHeight)
            .background(MaterialTheme.colorScheme.background)
            .border(width = 2.dp, color = FrameColor, shape = RoundedCornerShape(3.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val barTrueHeight = size.height * stockPercentage
            drawRoundRect(
                color = SecondaryColor,
                size = Size(size.width, barTrueHeight),
                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
                topLeft = androidx.compose.ui.geometry.Offset(
                    0f,
                    size.height - barTrueHeight
                )
            )
        }
    }
}

@Composable
fun FloatingButtonScreen(navController: NavHostController) {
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