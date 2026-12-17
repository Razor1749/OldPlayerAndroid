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
                0.0f to colors.darkMetalShadow,
                0.2f to colors.darkMetalStart,
                0.5f to colors.darkMetalMiddle,
                0.8f to colors.darkMetalEnd,
                1f to colors.darkMetalShadow,
            ),
            borderBrush = Brush.verticalGradient(
                0f to colors.darkMetalHighlight,
                0.3f to colors.darkMetalMiddle,
                0.7f to colors.darkMetalStart,
                1f to colors.darkMetalShadow
            ),
            baseColor = colors.darkMetalShadow,
            contentColor = IconPrimary
        )

        MetalButtonVariant.SILVER -> MetalButtonStyle(
            backgroundBrush = Brush.horizontalGradient(
                0.0f to colors.silverShadow,
                0.15f to colors.silverLight,
                0.35f to colors.silverMedium,
                0.5f to colors.silverHighlight,
                0.75f to colors.silverMedium,
                0.90f to colors.silverLight,
                1f to colors.silverShadow,
            ),
            borderBrush = Brush.verticalGradient(
                0f to colors.silverHighlight,
                0.3f to colors.silverLight,
                0.7f to colors.silverDark,
                1f to colors.silverShadow
            ),
            baseColor = colors.silverShadow,
            contentColor = IconInverse
        )
    }
}