package com.razor.player.ui.components.controls


import android.R.attr.contentDescription
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.razor.player.ui.components.button.MetalButton
import com.razor.player.ui.theme.Spacing
import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.size
import com.razor.player.R
import com.razor.player.ui.theme.IconSize


@Composable
fun TopControls(
    onLibraryClick: () -> Unit,
    onMenuClick: () -> Unit,
    onQueueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Spacing.Small),
        verticalAlignment = Alignment.CenterVertically
    ) {
        MetalButton(
            onClick = onLibraryClick,
            modifier = Modifier
                .fillMaxHeight()
                .weight(2f),
        ) {
            Text(
                text = "Библиотека",
                style = MaterialTheme.typography.bodyLarge,
                maxLines = 1
            )
        }
        MetalButton(
            onClick = onMenuClick,
            modifier = Modifier
                .fillMaxHeight()
                .weight(1f),
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_more_horiz),
                contentDescription = "Menu",
                modifier = Modifier.size(IconSize.Large)
            )
        }
        MetalButton(
            onClick = onQueueClick,
            modifier = Modifier
                .fillMaxHeight()
                .weight(2f),
        ) {
            Text(
                text = "Очередь",
                style = MaterialTheme.typography.bodyLarge,
                maxLines = 1
            )
        }
    }
}