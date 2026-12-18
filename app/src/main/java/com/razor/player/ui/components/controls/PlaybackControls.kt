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
import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.size
import com.razor.player.R
import com.razor.player.ui.theme.IconSize

@Composable
fun PlaybackControls(
    isPlaying: Boolean,
    onPreviousClick: () -> Unit,
    onPlayPauseClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier,
){

    val playButton = when(isPlaying){
        true -> R.drawable.ic_pause
        false -> R.drawable.ic_play_arrow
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
            Icon(
                painter = painterResource(R.drawable.ic_skip_previous),
                contentDescription = "previous",
                modifier = Modifier.size(IconSize.Large)
            )
        }
        MetalButton(
            variant = MetalButtonVariant.SILVER,
            modifier = Modifier
                .weight(1.1f)
                .fillMaxHeight(),
            onClick = onPlayPauseClick,
            ledState = ledState
        ) {
            Icon(
                painter = painterResource(playButton),
                contentDescription = "Play/Pouse",
                modifier = Modifier.size(IconSize.Large)
            )
        }
        MetalButton(
            variant = MetalButtonVariant.SILVER,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            onClick = onNextClick,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_skip_next),
                contentDescription = "Next",
                modifier = Modifier.size(IconSize.Large)
            )
        }
    }
}