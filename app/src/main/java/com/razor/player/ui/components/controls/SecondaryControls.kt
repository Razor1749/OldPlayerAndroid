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
            Text(text = "Shuffle")
        }
        MetalButton(
            onClick = onFavoriteClick,
            modifier = Modifier.fillMaxHeight().weight(1f),
            variant = MetalButtonVariant.DARK,
            ledState = if(isFavorite){MetalButtonLedState.ON}else{MetalButtonLedState.OFF}
        ){
            Text(text = "Favorite")
        }
        MetalButton(
            onClick = onRepeatClick,
            modifier = Modifier.fillMaxHeight().weight(1f),
            variant = MetalButtonVariant.DARK,
            ledState = if(isRepeatEnabled){MetalButtonLedState.ON}else{MetalButtonLedState.OFF}
        ){
            Text(text = "Repeat")
        }
    }
}