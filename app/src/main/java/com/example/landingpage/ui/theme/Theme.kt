package com.example.landingpage.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF00A8E8),
    onPrimary = Color.White,
    secondary = Color(0xFF006A9C),
    onSecondary = Color.White,
    background = Color(0xFFF5F5F5),
    onBackground = Color(0xFF1A2634),
    surface = Color.White,
    onSurface = Color(0xFF1A2634)
)

@Composable
fun EntroGroupTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(), // default Material3 typography
        shapes = Shapes(),
        content = content
    )
}
