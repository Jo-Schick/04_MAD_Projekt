package de.hsos.prog3.filamentmanagement.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun FilamentManagementTheme(content: @Composable () -> Unit) {
    val colorScheme = DarkColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TypographyPoppins,
    ) {
        content()
    }
}


private val DarkColorScheme = darkColorScheme(
    primary = PrimaryColor,
    secondary = SecondaryColor,
    tertiary = AccentColor,
    background = DarkGrayBackground,
    surface = DarkGrayBackground,
    onPrimary = Color.White,
    onSecondary = Color.Black
)