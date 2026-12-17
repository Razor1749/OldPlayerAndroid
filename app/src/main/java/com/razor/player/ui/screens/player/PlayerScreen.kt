package com.razor.player.ui.screens.player


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.razor.player.ui.components.controls.PlaybackControls
import com.razor.player.ui.components.controls.SecondaryControls
import com.razor.player.ui.components.progress.PlaybackProgressBar
import com.razor.player.ui.components.track.TrackInfo
import com.razor.player.ui.theme.Spacing

@Composable
fun PlayerScreen(
    modifier: Modifier = Modifier,
) {

    var isPlaying by remember{
        mutableStateOf(true)
    }
    var isShuffleEnabled by remember{
        mutableStateOf(false)
    }
    var isFavorite by remember{
        mutableStateOf(false)
    }
    var isRepeatEnabled by remember{
        mutableStateOf(false)
    }
    var positionMs by remember{
        mutableLongStateOf(35_000L)
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(Spacing.Medium),
        verticalArrangement = Arrangement.spacedBy(Spacing.Medium)
    ) {
        TrackInfo(
            title = "The Man Who Sold The World (Live Acoustic Version)",
            artist = "Nirvana"
        )

        PlaybackProgressBar(
            positionMs = positionMs,
            durationMs = 100_000L,
            onSeek = {NewPositionMs -> positionMs = NewPositionMs},
        )
        SecondaryControls(
            isShuffleEnabled = isShuffleEnabled,
            onShuffleClick = {isShuffleEnabled = !isShuffleEnabled},
            isFavorite = isFavorite,
            onFavoriteClick = {isFavorite = !isFavorite},
            isRepeatEnabled = isRepeatEnabled,
            onRepeatClick = {isRepeatEnabled = !isRepeatEnabled},
            modifier = Modifier.weight(1f)

        )

        PlaybackControls(
            isPlaying = isPlaying,
            onPreviousClick = {},
            onPlayPauseClick = {isPlaying = !isPlaying},
            onNextClick = {},
            modifier = Modifier.weight(1.5f)
        )
    }


}
