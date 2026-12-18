package com.razor.player.ui.components.visualizer

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import com.razor.player.ui.theme.LocalPlayerColors
import com.razor.player.ui.theme.VisualizerDimensions
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue

@Composable
fun AudioVisualizer(
    amplitudes: List<Float>,
    modifier: Modifier = Modifier
){
    val colors = LocalPlayerColors.current

    val animatedAmplitudes = amplitudes.mapIndexed { index, amplitude ->
        val animatedAmplitude by animateFloatAsState(
            targetValue = amplitude.coerceIn(0f, 1f),
            animationSpec = tween(durationMillis = 120),
            label = "Bar - $index"
        )
        animatedAmplitude
    }

    Canvas(
        modifier = modifier.fillMaxSize()
    ){
        if (animatedAmplitudes.isEmpty()) return@Canvas

        val spacing = VisualizerDimensions.BarSpacing.toPx()
        val totalSpacing = spacing * (animatedAmplitudes.size - 1)
        val barWidth = (size.width - totalSpacing)/animatedAmplitudes.size
        if (barWidth <=0f) return@Canvas

        animatedAmplitudes.forEachIndexed { index, amplitude ->
            val barHeight = size.height * amplitude.coerceIn(0f, 0.5f)
            val startX = index * (barWidth + spacing)
            val startY = size.height - barHeight
            drawRect(
                color = colors.visualizerActive,
                topLeft = Offset(startX, startY),
                size = Size(barWidth, barHeight)
            )
        }
    }
}