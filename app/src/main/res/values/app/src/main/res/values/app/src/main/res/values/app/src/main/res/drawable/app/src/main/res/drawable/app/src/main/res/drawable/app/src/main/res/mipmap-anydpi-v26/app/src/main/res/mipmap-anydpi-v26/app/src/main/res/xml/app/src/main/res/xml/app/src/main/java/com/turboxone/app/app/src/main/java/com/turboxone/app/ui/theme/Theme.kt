package com.turboxone.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TurboxColors = darkColorScheme(
    primary = Color(0xFF00E5FF),
    secondary = Color(0xFF008394),
    background = Color(0xFF070B10),
    surface = Color(0xFF0E151E),
    onPrimary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun TurboxTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TurboxColors,
        content = content
    )
}
