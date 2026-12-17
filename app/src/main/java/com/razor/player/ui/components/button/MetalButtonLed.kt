package com.razor.player.ui.components.button

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

import com.razor.player.ui.theme.LedDimensions
import com.razor.player.ui.theme.LocalPlayerColors

@Composable
internal fun MetalButtonLed(
    state: MetalButtonLedState,
    modifier: Modifier = Modifier
) {

    val colors = LocalPlayerColors.current

    val ledColor = when (state) {
        MetalButtonLedState.NONE -> return
        MetalButtonLedState.OFF -> colors.ledInactive
        MetalButtonLedState.ON -> colors.ledActive
    }

    val animatedLedColor by animateColorAsState(
        targetValue = ledColor,
        animationSpec = tween(durationMillis = 150),
        label = "LedColor"
    )

    Box(
        modifier = modifier
            .size(
                width = LedDimensions.Width,
                height = LedDimensions.Height
            )
            .clip(
                shape = RoundedCornerShape(LedDimensions.CornerRadius)
            )
            .background(animatedLedColor)
    )
}