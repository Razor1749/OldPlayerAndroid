package com.razor.player.ui.components.button


import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import com.razor.player.ui.theme.BorderWidth
import com.razor.player.ui.theme.ButtonAlpha
import com.razor.player.ui.theme.ButtonDimensions
import com.razor.player.ui.theme.CornerRadius
import com.razor.player.ui.theme.LedDimensions
import com.razor.player.ui.theme.LocalPlayerColors

@Composable
fun MetalButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: MetalButtonVariant = MetalButtonVariant.DARK,
    enabled: Boolean = true,
    ledState: MetalButtonLedState = MetalButtonLedState.NONE,
    content: @Composable () -> Unit
) {

    val colors = LocalPlayerColors.current

    val haptic = LocalHapticFeedback.current

    val shape = RoundedCornerShape(CornerRadius.Medium)

    val interactionSource = remember { MutableInteractionSource() }

    val isPressed by interactionSource.collectIsPressedAsState()

    val style = remember(variant, colors) {
        getMetalButtonStyle(
            variant = variant,
            colors = colors
        )
    }

    val buttonAlpha = if (enabled) {
        ButtonAlpha.ENABLED
    } else {
        ButtonAlpha.DISABLED
    }

    val currentDepth = when (isPressed) {
        true -> ButtonDimensions.PressedDepth
        false -> ButtonDimensions.Depth
    }

    val animatedDepth by animateDpAsState(
        targetValue = currentDepth,
        animationSpec = tween(durationMillis = 80),
        label = "ButtonDepth"
    )

    val topPadding = ButtonDimensions.Depth - animatedDepth


    Box(
        modifier = modifier
            .alpha(buttonAlpha)
            .clip(shape)
            .background(style.baseColor)
            .clickable(
                role = Role.Button,
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    onClick()
                },
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = animatedDepth, top = topPadding)
                .clip(shape)
                .background(style.backgroundBrush)
                .metalTexture(variant)
                .metalLighting(variant)
                .border(
                    width = BorderWidth.Thick,
                    brush = style.borderBrush,
                    shape = shape
                ),
            contentAlignment = Alignment.Center
        ) {
            CompositionLocalProvider(LocalContentColor provides style.contentColor) {
                MetalButtonLed(
                    state = ledState,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = LedDimensions.BottomPadding)
                )
                content()
            }
        }
    }

}