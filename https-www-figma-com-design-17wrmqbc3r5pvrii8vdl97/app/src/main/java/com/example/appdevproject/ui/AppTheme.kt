package com.example.appdevproject.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFFD94F30),
    onPrimary = Color.White,
    secondary = Color(0xFF2C6E6B),
    tertiary = Color(0xFFF0B35B),
    background = Color(0xFFF6F4EF),
    surface = Color(0xFFFFFCF7),
    surfaceVariant = Color(0xFFE8E1D6),
    onSurface = Color(0xFF20242A),
    onSurfaceVariant = Color(0xFF62605B)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFFB19F),
    secondary = Color(0xFF8BD1CD),
    tertiary = Color(0xFFFFD18A),
    background = Color(0xFF151719),
    surface = Color(0xFF202327),
    surfaceVariant = Color(0xFF34383D)
)

@Composable
fun AppDevTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
