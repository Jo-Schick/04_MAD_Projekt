package de.hsos.prog3.filamentmanagement.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.hsos.prog3.filamentmanagement.ui.theme.FrameColor
import de.hsos.prog3.filamentmanagement.ui.theme.SecondaryColor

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