package com.example.gittes.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = darkColorScheme(
    primary = TextPrimary,
    secondary = TextSecondary,
    background = BackgroundPrimary,
    surface = BackgroundSecondary,
    onPrimary = BackgroundPrimary,
    onSecondary = BackgroundPrimary,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun GitTesTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}