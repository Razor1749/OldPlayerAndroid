package com.razor.player.ui.components.controls

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.razor.player.ui.components.button.MetalButton
import com.razor.player.ui.components.button.MetalButtonLedState
import com.razor.player.ui.components.button.MetalButtonVariant
import com.razor.player.ui.theme.Spacing

@Composable
fun PlaybackControls(
    isPlaying: Boolean,
    onPreviousClick: () -> Unit,
    onPlayPauseClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier,
){

    val play = when(isPlaying){
        true -> "Play"
        false -> "Pause"
    }

    val ledState = when(isPlaying){
        true -> MetalButtonLedState.ON
        false -> MetalButtonLedState.OFF
    }

    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Spacing.Medium),
        verticalAlignment = Alignment.CenterVertically

    ){
        MetalButton(
            variant = MetalButtonVariant.SILVER,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            onClick = onPreviousClick,
        ) {
            Text(
                text = "PREV"
            )
        }
        MetalButton(
            variant = MetalButtonVariant.SILVER,
            modifier = Modifier
                .weight(1.3f)
                .fillMaxHeight(),
            onClick = onPlayPauseClick,
            ledState = ledState
        ) {
            Text(
                text = play
            )
        }
        MetalButton(
            variant = MetalButtonVariant.SILVER,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            onClick = onNextClick,
        ) {
            Text(
                text = "NEXT"
            )
        }
    }
}