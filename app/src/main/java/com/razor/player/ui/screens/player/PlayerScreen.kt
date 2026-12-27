package com.razor.player.ui.screens.player

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.razor.player.ui.components.controls.PlaybackControls
import com.razor.player.ui.components.controls.SecondaryControls
import com.razor.player.ui.components.controls.TopControls
import com.razor.player.ui.components.progress.PlaybackProgressBar
import com.razor.player.ui.components.track.TrackSection
import com.razor.player.ui.permission.getAudioPermission
import com.razor.player.ui.permission.hasAudioPermission
import com.razor.player.ui.theme.Spacing


@Composable
internal fun PlayerScreen(
    viewModel: PlayerViewModel,
    modifier: Modifier = Modifier,
) {


    val context = LocalContext.current

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.errorMessage){
        uiState.errorMessage?.let{message ->
            Toast.makeText(
                context,
                message,
                Toast.LENGTH_LONG
            ).show()
            viewModel.clearError()
        }

    }


    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        when (isGranted) {
            true -> viewModel.loadTracks()
            false -> {
                Toast.makeText(
                    context,
                    "Нет доступа к музыкальным файлам",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }



    val activeAmplitudes = remember {
        listOf(
            0.10f, 0.15f, 0.25f, 0.35f,
            0.50f, 0.70f, 0.90f, 1.00f,
            0.80f, 0.65f, 0.50f, 0.35f,
            0.25f, 0.15f, 0.10f, 0.20f,
            0.35f, 0.25f, 0.15f, 0.10f,
            0.20f, 0.35f, 0.50f, 0.65f,
            0.80f, 0.85f, 0.70f, 0.55f,
            0.40f, 0.30f, 0.20f, 0.10f
        )
    }

    val inactiveAmplitudes = remember(activeAmplitudes) {
        List(activeAmplitudes.size) { 0.1f }
    }

    val amplitudes = when (uiState.isPlaying) {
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
                    viewModel.loadTracks()
                } else {
                    permissionLauncher.launch(getAudioPermission())
                }
            },
            onMenuClick = {},
            onQueueClick = {},
            modifier = Modifier.weight(1f)
        )

        TrackSection(
            title = uiState.currentTrack?.title ?: "Выберите трек",
            artist = uiState.currentTrack?.artist ?: "Неизвестный исполнитель",
            audioFormat = uiState.currentTrack?.mimeType ?: "",
            trackNumber = if (uiState.currentTrack != null) {
                uiState.currentTrackIndex + 1
            } else {
                0
            },
            totalTracks = uiState.trackCount,
            amplitudes = amplitudes,
            modifier = Modifier.weight(3f)
        )

        PlaybackProgressBar(
            positionMs = uiState.positionMs,
            durationMs = uiState.currentTrack?.durationMs ?: 0L,
            onSeek = { newPositionMs ->
                viewModel.seekTo(newPositionMs)
            },
        )
        SecondaryControls(
            isShuffleEnabled = uiState.isShuffleEnabled,
            onShuffleClick = {viewModel.toggleShuffle()},
            isFavorite = uiState.isFavorite,
            onFavoriteClick = { viewModel.toggleFavorite()},
            isRepeatEnabled = uiState.isRepeatEnabled,
            onRepeatClick = {viewModel.toggleRepeat()},
            modifier = Modifier.weight(1f)

        )

        PlaybackControls(
            isPlaying = uiState.isPlaying,
            onPreviousClick = { viewModel.previousTrack() },
            onPlayPauseClick = {viewModel.togglePlayPause()},
            onNextClick = { viewModel.nextTrack() },
            modifier = Modifier.weight(1.5f)
        )
    }


}
