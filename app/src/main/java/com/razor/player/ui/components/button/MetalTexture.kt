package com.razor.player.ui.components.button

import androidx.compose.foundation.layout.offset
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import kotlin.random.Random
import androidx.compose.ui.graphics.Brush

internal fun Modifier.metalTexture(
    variant: MetalButtonVariant
): Modifier {

    return this.drawWithCache {

        val intensity:Float = when(variant){
            MetalButtonVariant.DARK -> 0.025f
            MetalButtonVariant.SILVER -> 0.055f
        }

        val random = Random(42)

        val lines = List(size.height.toInt()) {
            val alpha = random.nextFloat() * intensity

            if (random.nextBoolean()) {
                Color.White.copy(alpha = alpha)
            } else {
                Color.Black.copy(alpha = alpha)
            }
        }

        onDrawBehind {
            lines.forEachIndexed { index, color ->
                drawLine(
                    color = color,
                    start = Offset(0f, index + 0.5f),
                    end = Offset(size.width, index + 0.5f),
                    strokeWidth = 1f
                )
            }
        }
    }

}

internal fun Modifier.metalLighting(
    variant: MetalButtonVariant
): Modifier
{

    val lightingBrush = when (variant) {
        MetalButtonVariant.DARK -> Brush.verticalGradient(
            0f to Color.White.copy(alpha = 0.18f),
            0.15f to Color.White.copy(alpha = 0.06f),
            0.45f to Color.Transparent,
            0.75f to Color.Black.copy(alpha = 0.08f),
            1f to Color.Black.copy(alpha = 0.35f),
        )

        MetalButtonVariant.SILVER -> Brush.verticalGradient(
            0f to Color.White.copy(alpha = 0.3f),
            0.15f to Color.White.copy(alpha = 0.1f),
            0.45f to Color.Transparent,
            0.75f to Color.Black.copy(alpha = 0.05f),
            1f to Color.Black.copy(alpha = 0.22f),
        )
    }

    0f to Color.White.copy(alpha = 0.18f)

    return this.drawWithCache {
        onDrawBehind {
            drawRect(
                brush = lightingBrush
            )
        }
    }

}