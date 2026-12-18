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
import com.razor.player.ui.components.controls.TopControls
import com.razor.player.ui.components.progress.PlaybackProgressBar
import com.razor.player.ui.components.track.TrackSection
import com.razor.player.ui.theme.Spacing
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import com.razor.player.ui.permission.getAudioPermission
import com.razor.player.ui.permission.hasAudioPermission
import android.widget.Toast

@Composable
fun PlayerScreen(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        val permissionAsText = when(isGranted){
            true -> "Доступ к музыке предоставлен"
            false -> "Доступ к музыке запрещен"
        }
        Toast.makeText(
            context,
            permissionAsText,
            Toast.LENGTH_SHORT
        ).show()
    }


    var isPlaying by remember {
        mutableStateOf(true)
    }
    var isShuffleEnabled by remember {
        mutableStateOf(false)
    }
    var isFavorite by remember {
        mutableStateOf(false)
    }
    var isRepeatEnabled by remember {
        mutableStateOf(false)
    }
    var positionMs by remember {
        mutableLongStateOf(35_000L)
    }

    val activeAmplitudes = listOf(
        0.10f, 0.15f, 0.25f, 0.35f,
        0.50f, 0.70f, 0.90f, 1.00f,
        0.80f, 0.65f, 0.50f, 0.35f,
        0.25f, 0.15f, 0.10f, 0.20f,
        0.35f, 0.25f, 0.15f, 0.10f,
        0.20f, 0.35f, 0.50f, 0.65f,
        0.80f, 0.85f, 0.70f, 0.55f,
        0.40f, 0.30f, 0.20f, 0.10f
    )

    val inactiveAmplitudes = List(activeAmplitudes.size) { 0.1f }

    val amplitudes = when (isPlaying) {
        true -> activeAmplitudes
        false -> inactiveAmplitudes
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(Spacing.Medium),
        verticalArrangement = Arrangement.spacedBy(Spacing.Small)
    ) {
        TopControls(
            onLibraryClick = {
                if (hasAudioPermission(context)) {
                    Toast.makeText(
                        context,
                        "Открытие библиотеки",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    permissionLauncher.launch(getAudioPermission())
                }
            },
            onMenuClick = {},
            onQueueClick = {},
            modifier = Modifier.weight(1f)
        )

        TrackSection(
            title = "Night Drive",
            artist = "LUMA",
            audioFormat = "FLAC",
            trackNumber = 12,
            totalTracks = 145,
            amplitudes = amplitudes,
            modifier = Modifier.weight(3f)
        )

        PlaybackProgressBar(
            positionMs = positionMs,
            durationMs = 100_000L,
            onSeek = { newPositionMs -> positionMs = newPositionMs },
        )
        SecondaryControls(
            isShuffleEnabled = isShuffleEnabled,
            onShuffleClick = { isShuffleEnabled = !isShuffleEnabled },
            isFavorite = isFavorite,
            onFavoriteClick = { isFavorite = !isFavorite },
            isRepeatEnabled = isRepeatEnabled,
            onRepeatClick = { isRepeatEnabled = !isRepeatEnabled },
            modifier = Modifier.weight(1f)

        )

        PlaybackControls(
            isPlaying = isPlaying,
            onPreviousClick = {},
            onPlayPauseClick = { isPlaying = !isPlaying },
            onNextClick = {},
            modifier = Modifier.weight(1.5f)
        )
    }


}
