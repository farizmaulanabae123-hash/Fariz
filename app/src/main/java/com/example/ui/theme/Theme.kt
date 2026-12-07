package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = DarkIndigo,
    onPrimary = Color(0xFF101347),
    primaryContainer = DarkIndigoContainer,
    onPrimaryContainer = Color(0xFFE0E4FF),
    secondary = DarkCoral,
    onSecondary = Color(0xFF3E0B00),
    secondaryContainer = DarkCoralContainer,
    onSecondaryContainer = Color(0xFFFFDBD2),
    tertiary = DarkMint,
    onTertiary = Color(0xFF003731),
    tertiaryContainer = DarkMintContainer,
    onTertiaryContainer = Color(0xFFCCFBF1),
    background = DarkStudioBg,
    onBackground = DarkText,
    surface = DarkStudioSurface,
    onSurface = DarkText,
    surfaceVariant = DarkStudioCard,
    onSurfaceVariant = DarkMutedText,
    surfaceContainerLowest = Color(0xFF0D0F18),
    surfaceContainerLow = DarkStudioSurface,
    surfaceContainer = DarkStudioCard,
    surfaceContainerHigh = Color(0xFF2B3046),
    outline = Color(0xFF3A405C),
    error = Color(0xFFFFB4AB)
)

private val LightColorScheme = lightColorScheme(
    primary = InkIndigo,
    onPrimary = Color.White,
    primaryContainer = InkIndigoContainer,
    onPrimaryContainer = InkOnIndigoContainer,
    secondary = CoralBrush,
    onSecondary = Color.White,
    secondaryContainer = CoralBrushContainer,
    onSecondaryContainer = CoralOnBrushContainer,
    tertiary = MintTeal,
    onTertiary = Color.White,
    tertiaryContainer = MintTealContainer,
    onTertiaryContainer = MintOnTealContainer,
    background = SketchPaper,
    onBackground = SketchInkText,
    surface = SketchCard,
    onSurface = SketchInkText,
    surfaceVariant = SketchParchment,
    onSurfaceVariant = SketchMutedText,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = SketchPaper,
    surfaceContainer = SketchParchment,
    surfaceContainerHigh = Color(0xFFECE4D8),
    outline = SketchOutline,
    error = Color(0xFFDC2626)
)

val DrawingRizzShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun DrawingRizzTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = DrawingRizzShapes,
        content = content
    )
}
