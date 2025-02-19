package de.hsos.prog3.filamentmanagement.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.github.skydoves.colorpicker.compose.*
import de.hsos.prog3.filamentmanagement.utils.toHex

@Composable
fun ColorPicker(
    selectedColor: Color,
    onColorSelected: (Color) -> Unit,
) {
    val controller = rememberColorPickerController()
    var colorState by remember { mutableStateOf(selectedColor) }

    Column(modifier = Modifier.fillMaxWidth()) {

        HsvColorPicker(
            modifier = Modifier
                .height(200.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(100.dp)),
            controller = controller,
            onColorChanged = { colorEnvelope ->
                colorState = colorEnvelope.color
            }
        )

        LaunchedEffect(controller) {
            snapshotFlow { controller.selectedColor.value }
                .collect { newColor ->
                    onColorSelected(newColor)
                }
        }

        Row(
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(colorState)
            )

            Text(
                text = "HEX: ${colorState.toHex()}",
                style = MaterialTheme.typography.titleSmall
            )
        }

    }
}