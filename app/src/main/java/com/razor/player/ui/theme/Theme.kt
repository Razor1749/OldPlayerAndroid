package com.razor.player.ui.theme


import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf


private val PlayerColorScheme = darkColorScheme(
    primary = SilverLight,
    onPrimary = IconInverse,
    secondary = SilverMedium,
    onSecondary = IconInverse,
    tertiary = SilverHighlight,
    onTertiary = IconInverse,
    background = Black,
    onBackground = TextPrimary,
    surface = Graphite,
    onSurface = TextPrimary,
    surfaceVariant = LightGraphite,
    onSurfaceVariant = TextSecondary,
    outline = BorderMedium,
    outlineVariant = Divider

)


private val DarkPlayerColors = PlayerColors(
    darkMetalShadow = DarkMetalShadow,
    darkMetalStart = DarkMetalStart,
    darkMetalMiddle = DarkMetalMiddle,
    darkMetalEnd = DarkMetalEnd,
    darkMetalHighlight = DarkMetalHighlight,
    silverShadow = SilverShadow,
    silverDark = SilverDark,
    silverMedium = SilverMedium,
    silverLight = SilverLight,
    silverHighlight = SilverHighlight,
    ledActive = LedActive,
    ledInactive = LedInactive,
    progressActive = ProgressActive,
    progressInactive = ProgressInactive,
    visualizerActive = VisualizerActive
)


internal val LocalPlayerColors = staticCompositionLocalOf {
    DarkPlayerColors
}

@Composable
fun PlayerTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        value = LocalPlayerColors provides DarkPlayerColors
    ) {
        MaterialTheme(
            colorScheme = PlayerColorScheme,
            typography = Typography,
            content = content
        )
    }
}