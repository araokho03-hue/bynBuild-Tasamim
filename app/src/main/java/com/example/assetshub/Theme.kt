package com.example.assetshub

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Dark = darkColorScheme(
    primary = Color(0xFF9D86FF), onPrimary = Color(0xFF1A1033),
    background = Color(0xFF13111E), surface = Color(0xFF1D1A2E),
    surfaceVariant = Color(0xFF28243D), onBackground = Color(0xFFEDEAF7),
    onSurface = Color(0xFFEDEAF7), onSurfaceVariant = Color(0xFFB4AECB),
    secondary = Color(0xFFFF7AA8)
)
private val Light = lightColorScheme(
    primary = Color(0xFF6D4AFF), onPrimary = Color.White,
    background = Color(0xFFF7F5FC), surface = Color.White,
    surfaceVariant = Color(0xFFECE8F7), onBackground = Color(0xFF1B1730),
    onSurface = Color(0xFF1B1730), onSurfaceVariant = Color(0xFF5D5775),
    secondary = Color(0xFFE11D74)
)

@Composable
fun AssetsTheme(dark: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (dark) Dark else Light, content = content)
}
