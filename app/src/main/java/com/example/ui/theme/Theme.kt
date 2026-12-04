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

private val LightColorScheme = lightColorScheme(
    primary = CarbonInk,
    onPrimary = PureStudioWhite,
    primaryContainer = AviationCobaltLightContainer,
    onPrimaryContainer = AviationCobaltDarkInk,
    secondary = AviationCobalt,
    onSecondary = PureStudioWhite,
    secondaryContainer = StudioPedestal,
    onSecondaryContainer = CarbonInk,
    tertiary = StockEmerald,
    onTertiary = PureStudioWhite,
    tertiaryContainer = StockEmeraldContainer,
    onTertiaryContainer = StockEmerald,
    background = GalleryCanvas,
    onBackground = CarbonInk,
    surface = PureStudioWhite,
    onSurface = CarbonInk,
    surfaceVariant = StudioPedestal,
    onSurfaceVariant = SlateSecondaryInk,
    surfaceContainerLowest = PureStudioWhite,
    surfaceContainerLow = StudioPedestal,
    surfaceContainer = StudioPedestal,
    surfaceContainerHigh = StudioSurfaceHigh,
    surfaceContainerHighest = StudioSurfaceHigh,
    inverseSurface = CarbonInk,
    inverseOnSurface = PureStudioWhite,
    inversePrimary = LuminousCobalt,
    outline = StudioHairline,
    outlineVariant = StudioSurfaceHigh,
    error = SaleCrimson,
    onError = PureStudioWhite,
    errorContainer = SaleCrimsonContainer,
    onErrorContainer = SaleCrimson
)

private val DarkColorScheme = darkColorScheme(
    primary = LuminousCobalt,
    onPrimary = ObsidianCanvas,
    primaryContainer = LuminousCobaltContainer,
    onPrimaryContainer = IceWhiteInk,
    secondary = LuminousSky,
    onSecondary = ObsidianCanvas,
    secondaryContainer = ObsidianCard,
    onSecondaryContainer = IceWhiteInk,
    tertiary = Color(0xFF34D399),
    onTertiary = ObsidianCanvas,
    tertiaryContainer = StockEmeraldDarkContainer,
    onTertiaryContainer = StockEmeraldContainer,
    background = ObsidianCanvas,
    onBackground = IceWhiteInk,
    surface = ObsidianSurface,
    onSurface = IceWhiteInk,
    surfaceVariant = ObsidianCard,
    onSurfaceVariant = MistSecondaryInk,
    surfaceContainerLowest = ObsidianCanvas,
    surfaceContainerLow = ObsidianSurface,
    surfaceContainer = ObsidianCard,
    surfaceContainerHigh = ObsidianSurfaceHigh,
    surfaceContainerHighest = ObsidianSurfaceHigh,
    inverseSurface = ObsidianCard,
    inverseOnSurface = IceWhiteInk,
    inversePrimary = AviationCobalt,
    outline = ObsidianHairline,
    outlineVariant = ObsidianCard,
    error = Color(0xFFF87171),
    onError = ObsidianCanvas,
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFEE2E2)
)

val DroneFlyShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun DroneFlyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = DroneFlyShapes,
        content = content
    )
}
