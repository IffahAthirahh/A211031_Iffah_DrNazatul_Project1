package com.example.a211031_iffah_drnazatul_project1.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = AquaPrimary,
    onPrimary = AquaOnPrimary,
    primaryContainer = AquaPrimaryContainer,
    onPrimaryContainer = AquaOnPrimaryContainer,
    secondary = AquaSecondary,
    onSecondary = AquaOnSecondary,
    secondaryContainer = AquaSecondaryContainer,
    onSecondaryContainer = AquaOnSecondaryContainer,
    background = AquaBackground,
    surface = AquaSurface,
    surfaceVariant = AquaSurfaceVariant,
    onSurfaceVariant = AquaOnSurfaceVariant
)

private val DarkColorScheme = darkColorScheme(
    primary = AquaPrimaryDark,
    onPrimary = AquaOnPrimaryDark,
    primaryContainer = AquaPrimaryContainerDark,
    onPrimaryContainer = AquaOnPrimaryContainerDark,
    secondary = AquaSecondaryDark,
    onSecondary = AquaOnSecondaryDark,
    secondaryContainer = AquaSecondaryContainerDark,
    onSecondaryContainer = AquaOnSecondaryContainerDark,
    background = AquaBackgroundDark,
    surface = AquaSurfaceDark,
    surfaceVariant = AquaSurfaceVariantDark,
    onSurfaceVariant = AquaOnSurfaceVariantDark
)

@Composable
fun A211031_DrNazatul_Lab01Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes, // Uses default shapes unless you created custom ones
        content = content
    )
}