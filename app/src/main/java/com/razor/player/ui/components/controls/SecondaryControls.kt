package com.razor.player.ui.components.controls

import androidx.compose.foundation.gestures.scrollable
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
fun SecondaryControls(
  isShuffleEnabled: Boolean,
  isFavorite: Boolean,
  isRepeatEnabled: Boolean,
  onShuffleClick: () -> Unit,
  onFavoriteClick: () -> Unit,
  onRepeatClick: () -> Unit,
  modifier: Modifier = Modifier
){
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Spacing.Medium),
        verticalAlignment = Alignment.CenterVertically
    ){
        MetalButton(
            onClick = onShuffleClick,
            modifier = Modifier.fillMaxHeight().weight(1f),
            variant = MetalButtonVariant.DARK,
            ledState = if(isShuffleEnabled){MetalButtonLedState.ON}else{MetalButtonLedState.OFF}
        ){
            Icon(
                painter = painterResource(R.drawable.ic_shuffle),
                contentDescription = "Shuffle",
                modifier = Modifier.size(IconSize.Medium)
            )
        }
        MetalButton(
            onClick = onFavoriteClick,
            modifier = Modifier.fillMaxHeight().weight(1f),
            variant = MetalButtonVariant.DARK,
            ledState = if(isFavorite){MetalButtonLedState.ON}else{MetalButtonLedState.OFF}
        ){
            Icon(
                painter = painterResource(R.drawable.ic_favorite),
                contentDescription = "Favorite",
                modifier = Modifier.size(IconSize.Medium)
            )
        }
        MetalButton(
            onClick = onRepeatClick,
            modifier = Modifier.fillMaxHeight().weight(1f),
            variant = MetalButtonVariant.DARK,
            ledState = if(isRepeatEnabled){MetalButtonLedState.ON}else{MetalButtonLedState.OFF}
        ){
            Icon(
                painter = painterResource(R.drawable.ic_repeat),
                contentDescription = "Repeat",
                modifier = Modifier.size(IconSize.Medium)
            )
        }
    }
}