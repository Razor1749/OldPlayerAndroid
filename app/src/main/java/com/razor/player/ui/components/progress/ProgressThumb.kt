package com.razor.player.ui.components.progress

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import com.razor.player.ui.theme.LocalPlayerColors
import com.razor.player.ui.theme.ProgressDimensions

@Composable
internal fun ProgressThumb(
    modifier: Modifier = Modifier
){
    val colors = LocalPlayerColors.current
    val thumbBrush = Brush.verticalGradient(
        0f to colors.silverHighlight,
        0.25f to colors.silverLight,
        0.5f to colors.silverMedium,
        0.8f to colors.silverDark,
        1f to colors.silverShadow
    )

    Box(
        modifier = modifier
            .size(ProgressDimensions.ThumbSize)
            .border(
                width = ProgressDimensions.ThumbBorderWidth,
                color = colors.silverShadow
            )
            .clip(RoundedCornerShape(ProgressDimensions.ThumbCornerRadius))
            .background(thumbBrush)

    ){
        
    }
}