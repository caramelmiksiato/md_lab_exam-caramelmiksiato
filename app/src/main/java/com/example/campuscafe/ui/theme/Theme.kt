package com.example.campuscafe.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CafeColors = lightColorScheme(
    primary = Color(0xFF6D4C41),          // coffee brown
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDBC9),
    onPrimaryContainer = Color(0xFF3E2723),
    secondary = Color(0xFF8D6E63),
    background = Color(0xFFFFFBF8),
    surface = Color(0xFFFFFBF8)
)

@Composable
fun CampusCafeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CafeColors,
        content = content
    )
}
