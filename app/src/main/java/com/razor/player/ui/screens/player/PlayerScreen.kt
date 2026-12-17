package com.razor.player.ui.screens.player


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier

import com.razor.player.ui.components.button.MetalButton
import com.razor.player.ui.components.button.MetalButtonLedState
import com.razor.player.ui.components.button.MetalButtonVariant
import com.razor.player.ui.theme.Spacing

@Composable
fun PlayerScreen(
    modifier: Modifier = Modifier,
) {

    var isLedEnabled by remember {
        mutableStateOf(false)
    }

    val ledState = if (isLedEnabled) {
        MetalButtonLedState.ON
    } else {
        MetalButtonLedState.OFF
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(Spacing.Medium),
        verticalArrangement = Arrangement.spacedBy(Spacing.Medium)
    ) {
        MetalButton(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            onClick = { isLedEnabled = !isLedEnabled },
            variant = MetalButtonVariant.SILVER,
            ledState = ledState
        ) {
            Text(
                text = "SILVER",

                )
        }
        MetalButton(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            onClick = { isLedEnabled = !isLedEnabled },
            variant = MetalButtonVariant.DARK,
            ledState = ledState
        ) {
            Text(
                text = "DARK",

                )

        }
    }

}
