package com.razor.player.ui.components.button

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import com.razor.player.ui.theme.IconInverse
import com.razor.player.ui.theme.IconPrimary
import com.razor.player.ui.theme.PlayerColors

internal data class MetalButtonStyle(
    val backgroundBrush: Brush,
    val borderBrush: Brush,
    val baseColor: Color,
    val contentColor: Color,
)

internal fun getMetalButtonStyle(
    variant: MetalButtonVariant,
    colors: PlayerColors,
): MetalButtonStyle {
    return when (variant) {
        MetalButtonVariant.DARK -> MetalButtonStyle(
            backgroundBrush = Brush.horizontalGradient(
                0f to colors.darkMetalStart,
                0.15f to colors.darkMetalEnd,
                0.45f to colors.darkMetalMiddle,
                0.75f to colors.darkMetalEnd,
                1f to colors.darkMetalStart
            ),
            borderBrush = Brush.verticalGradient(
                0f to colors.silverMedium,
                0.08f to colors.darkMetalHighlight,
                0.35f to colors.darkMetalMiddle,
                0.8f to colors.darkMetalStart,
                1f to colors.darkMetalShadow
            ),
            baseColor = colors.darkMetalShadow,
            contentColor = IconPrimary
        )

        MetalButtonVariant.SILVER -> MetalButtonStyle(
            backgroundBrush = Brush.horizontalGradient(
                0f to colors.silverDark,
                0.08f to colors.silverMedium,
                0.22f to colors.silverLight,
                0.48f to colors.silverMedium,
                0.72f to colors.silverLight,
                0.92f to colors.silverMedium,
                1f to colors.silverDark
            ),
            borderBrush = Brush.verticalGradient(
                0f to colors.silverHighlight,
                0.12f to colors.silverLight,
                0.5f to colors.silverMedium,
                0.85f to colors.silverDark,
                1f to colors.silverShadow
            ),
            baseColor = colors.silverShadow,
            contentColor = IconInverse
        )
    }
}