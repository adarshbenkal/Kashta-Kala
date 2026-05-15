package com.example.kashtakalapre.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF8B4513),
    secondary = Color(0xFFA0522D),
    tertiary = Color(0xFFCD853F),
    background = Color(0xFFFFF8F0),
    surface = Color(0xFFFDEBD0),
    error = Color(0xFFFF0000)
)

@Composable
fun KashtaKalaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}