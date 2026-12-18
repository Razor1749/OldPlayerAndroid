package com.razor.player.ui.components.track


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import com.razor.player.ui.components.visualizer.AudioVisualizer
import com.razor.player.ui.theme.Spacing

@Composable
fun TrackSection(
    title: String,
    artist: String,
    audioFormat: String,
    trackNumber: Int,
    totalTracks: Int,
    amplitudes: List<Float>,
    modifier: Modifier = Modifier,
    artwork: Painter? = null
){
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Spacing.ExtraLarge),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AlbumArtwork(
            artwork = artwork,
            modifier = Modifier.fillMaxHeight()
        )
        Column(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(Spacing.Small),
            horizontalAlignment = Alignment.Start
        ) {
            TrackInfo(
                title = title,
                artist = artist,
                audioFormat = audioFormat,
                trackNumber = trackNumber,
                totalTracks = totalTracks
            )
            AudioVisualizer(
                amplitudes = amplitudes,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )
        }
    }
}