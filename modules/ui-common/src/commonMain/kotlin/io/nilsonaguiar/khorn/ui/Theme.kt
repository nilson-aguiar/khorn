package io.nilsonaguiar.khorn.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val DarkColorScheme =
    darkColorScheme(
        primary = Color(0xFF00FF00), // Bright Green
        secondary = Color(0xFF3C8CE6), // Bright Blue
        tertiary = Color(0xFF004400), // Dark Green for Focus Highlight
        background = Color(0xFF000000), // Black
        surface = Color(0xFF1E1E1E), // Dark Gray
        onPrimary = Color.Black,
        onSecondary = Color.White,
        onTertiary = Color(0xFF00FF00), // Bright Green on Dark Green
        onBackground = Color(0xFF00FF00),
        onSurface = Color(0xFF00FF00),
    )

val MonospaceTypography =
    Typography(
        bodyLarge =
            TextStyle(
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                letterSpacing = 0.5.sp,
            ),
        titleLarge =
            TextStyle(
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                lineHeight = 28.sp,
                letterSpacing = 0.sp,
            ),
        labelSmall =
            TextStyle(
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Medium,
                fontSize = 11.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.5.sp,
            ),
    )

@Composable
fun KhornTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = MonospaceTypography,
        content = content,
    )
}
