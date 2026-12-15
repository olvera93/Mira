package com.olvera.mira.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MiraColorScheme = darkColorScheme(
    primary = Gold,
    onPrimary = OnCream,
    primaryContainer = Amber,
    onPrimaryContainer = Cream,
    secondary = Cream,
    onSecondary = OnCream,
    secondaryContainer = Graphite,
    onSecondaryContainer = TextPrimary,
    tertiary = GoldDeep,
    background = Ink,
    onBackground = TextPrimary,
    surface = Charcoal,
    onSurface = TextPrimary,
    surfaceVariant = Graphite,
    onSurfaceVariant = TextMuted,
    surfaceContainer = Charcoal,
    surfaceContainerHigh = Graphite,
    outline = Smoke,
    outlineVariant = Smoke,
    error = ErrorRed
)

/** Mira is designed dark-first, so the theme does not follow the system setting. */
@Composable
fun MiraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MiraColorScheme,
        typography = Typography,
        content = content
    )
}
