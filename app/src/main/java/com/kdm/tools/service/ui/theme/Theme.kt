package com.kdm.tools.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val KdmRed       = Color(0xFFE53935)
val KdmRedDeep   = Color(0xFFB71C1C)
val KdmRedGlow   = Color(0xFFFF5252)
val KdmBlack     = Color(0xFF0A0A0A)
val KdmSurface   = Color(0xFF141414)
val KdmSurface2  = Color(0xFF1E1E1E)
val KdmTextMuted = Color(0xFF8A8A8A)

private val KdmColors = darkColorScheme(
    primary = KdmRed,
    onPrimary = Color.White,
    secondary = KdmRedGlow,
    onSecondary = Color.Black,
    background = KdmBlack,
    onBackground = Color(0xFFF5F5F5),
    surface = KdmSurface,
    onSurface = Color(0xFFF0F0F0),
    surfaceVariant = KdmSurface2,
    onSurfaceVariant = KdmTextMuted,
    error = Color(0xFFFF1744),
)

@Composable
fun KdmTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = KdmColors, content = content)
}