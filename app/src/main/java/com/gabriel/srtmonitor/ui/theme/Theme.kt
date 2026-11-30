package com.gabriel.srtmonitor.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** All app colours in one place — change these to re-skin the app. */
object Palette {
    // Base: black, with Nevion green accents
    val Background = Color(0xFF000000)
    val Surface = Color(0xFF0B0F0A)
    val SurfaceHigh = Color(0xFF1C2A14)       // selected segment
    val Field = Color(0xFF070A06)             // text-field fill
    val Outline = Color(0xFF2A3A22)
    val Accent = Color(0xFF8DC63F)            // Nevion green
    val AccentCyan = Color(0xFFB8E07A)        // light green (secondary)
    val Go = Color(0xFF6DBE2E)                // concentrated green for PLAY
    val OnGo = Color(0xFF071003)
    val DataFill = Color(0x178DC63F)          // light transparent green panels (~9%)
    val DataBorder = Color(0x478DC63F)        // panel outline (~28%)
    val Text = Color(0xFFF2F5F0)
    val Muted = Color(0xFF93A08C)
    val Live = Color(0xFFFF3B4E)
    val Good = Color(0xFF8DC63F)
    val Warn = Color(0xFFFFB547)
    val Bad = Color(0xFFFF5C6C)

    // chart lines
    val ChartBuffer = Color(0xFFF5D547)
    val ChartRtt = Color(0xFFFF7A59)
    val ChartLatency = Color(0xFFB388FF)
    val ChartBandwidth = Color(0xFF8DC63F)
}

private val scheme = darkColorScheme(
    primary = Palette.Accent,
    onPrimary = Color.White,
    secondary = Palette.AccentCyan,
    background = Palette.Background,
    onBackground = Palette.Text,
    surface = Palette.Surface,
    onSurface = Palette.Text,
    surfaceVariant = Palette.SurfaceHigh,
    onSurfaceVariant = Palette.Muted,
    outline = Palette.Outline,
    error = Palette.Bad,
)

@Composable
fun SrtTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = scheme, content = content)
}
