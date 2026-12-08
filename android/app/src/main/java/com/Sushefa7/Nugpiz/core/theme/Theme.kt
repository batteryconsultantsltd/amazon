package com.Sushefa7.Nugpiz.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AmazonColorScheme = darkColorScheme(
    primary = AccentViolet,
    onPrimary = TextPrimary,
    primaryContainer = AccentVioletLight,
    onPrimaryContainer = DeepVoid,
    secondary = AccentLilac,
    onSecondary = DeepVoid,
    secondaryContainer = SurfaceTile,
    onSecondaryContainer = TextPrimary,
    tertiary = SignalAmber,
    onTertiary = DeepVoid,
    background = BaseGraphite,
    onBackground = TextPrimary,
    surface = SurfaceCard,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceTile,
    onSurfaceVariant = TextSecondary,
    outline = TextMuted,
    outlineVariant = SurfacePressed,
    error = DangerRose,
    onError = DeepVoid
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AmazonColorScheme,
        typography = AppTypography,
        content = content
    )
}
