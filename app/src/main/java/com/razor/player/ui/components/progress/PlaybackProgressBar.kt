package com.razor.player.ui.components.progress

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import com.razor.player.ui.theme.LocalPlayerColors
import com.razor.player.ui.theme.ProgressDimensions
import com.razor.player.ui.theme.Spacing
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.unit.dp

@Composable
fun PlaybackProgressBar(
    positionMs: Long,
    durationMs: Long,
    onSeek: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalPlayerColors.current

    val progress: Float = if (durationMs > 0) {
        (positionMs.toFloat() / durationMs).coerceIn(0f, 1f)
    } else {
        0f
    }


    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Spacing.Medium),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = formatTime(positionMs),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyMedium

        )
        BoxWithConstraints(
            modifier = Modifier
                .weight(1f)
                .height(ProgressDimensions.TouchHeight)
                .pointerInput(durationMs, onSeek) {
                    detectTapGestures { offset ->
                        if (durationMs <= 0 || size.width <= 0) return@detectTapGestures
                        val touchX = offset.x
                        val width = size.width
                        val fraction = (touchX / width).coerceIn(0f, 1f)
                        val newPositionMs = (fraction * durationMs).toLong()
                        onSeek(newPositionMs)
                    }
                }
                .pointerInput(durationMs, onSeek) {
                    detectHorizontalDragGestures { change, _ ->
                        if (durationMs <= 0 || size.width <= 0) return@detectHorizontalDragGestures
                        val dragX = change.position.x
                        val width = size.width
                        val fraction = (dragX / width).coerceIn(0f, 1f)
                        val newPositionMs = (fraction * durationMs).toLong()
                        onSeek(newPositionMs)
                    }
                },
            contentAlignment = Alignment.CenterStart
        ) {
            val availableWidth =
                (maxWidth - ProgressDimensions.ThumbSize).coerceAtLeast(0.dp)
            val thumbOffset = availableWidth * progress
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(ProgressDimensions.Height)
                    .clip(RoundedCornerShape(ProgressDimensions.CornerRadius))
                    .background(color = colors.progressInactive)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress)
                        .fillMaxHeight()
                        .background(color = colors.progressActive)
                ) {

                }
            }
            ProgressThumb(
                modifier = Modifier.offset(x = thumbOffset)
            )
        }
        Text(
            text = formatTime(durationMs),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}