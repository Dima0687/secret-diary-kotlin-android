package de.eisner.secretdiary.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF7A3E1D),
    onPrimary = Color(0xFFFFF8EE),
    primaryContainer = Color(0xFFEAD4B8),
    onPrimaryContainer = Color(0xFF381A08),
    secondary = Color(0xFF9E2A2B),
    onSecondary = Color.White,
    surface = Color(0xFFF7F1E1),
    onSurface = Color(0xFF2C221E),
    surfaceVariant = Color(0xFFE8DAC3),
    onSurfaceVariant = Color(0xFF52433A)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFE0A96D),
    onPrimary = Color(0xFF3B2005),
    primaryContainer = Color(0xFF5C3B18),
    onPrimaryContainer = Color(0xFFFCECDD),
    secondary = Color(0xFFE05A47),
    onSecondary = Color.White,
    surface = Color(0xFF1B1613),
    onSurface = Color(0xFFEAD8C3),
    surfaceVariant = Color(0xFF2C241F),
    onSurfaceVariant = Color(0xFFB8A898)
)

@Composable
fun SecretDiaryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}