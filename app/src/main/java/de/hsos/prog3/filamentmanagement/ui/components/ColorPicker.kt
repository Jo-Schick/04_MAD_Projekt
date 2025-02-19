package de.hsos.prog3.filamentmanagement.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.github.skydoves.colorpicker.compose.BrightnessSlider
import com.github.skydoves.colorpicker.compose.HsvColorPicker
import com.github.skydoves.colorpicker.compose.rememberColorPickerController

@Composable
fun ColorPicker(
    selectedColor: Color,
    onColorSelected: (Color) -> Unit,
) {
    val controller = rememberColorPickerController()
    var colorState by remember { mutableStateOf(selectedColor) }

    LaunchedEffect(controller) {
        snapshotFlow { controller.selectedColor.value }
            .collect { newColor ->
                onColorSelected(newColor)
            }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // HSV Color Picker
        HsvColorPicker(
            modifier = Modifier
                .weight(1f)
                .height(200.dp),
            controller = controller,
            onColorChanged = { colorEnvelope ->
                colorState = colorEnvelope.color
            }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BrightnessSlider(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                controller = controller
            )
            Spacer(Modifier.padding(20.dp))
            FilamentIcon(colorState, 100.dp)
        }
    }

}