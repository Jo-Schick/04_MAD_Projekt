package de.hsos.prog3.filamentmanagement.utils

import androidx.compose.ui.graphics.Color

fun Color.toHex(): String {
    return String.format(
        "#%02X%02X%02X",
        (red * 255).toInt(),
        (green * 255).toInt(),
        (blue * 255).toInt()
    )
}