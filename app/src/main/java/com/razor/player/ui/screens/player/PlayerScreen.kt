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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import com.razor.player.data.local.mediastore.MediaStoreAudio
import com.razor.player.data.local.mediastore.MediaStoreAudioDataSource
import com.razor.player.playback.AudioPlayer
import kotlinx.coroutines.launch
import androidx.compose.runtime.DisposableEffect


@Composable
fun PlayerScreen(
    modifier: Modifier = Modifier,
) {


    val context = LocalContext.current

    val audioDataSource = remember(context) {
        MediaStoreAudioDataSource(context.contentResolver)
    }

    val audioPlayer = remember(context) {
        AudioPlayer(context)
    }

    DisposableEffect(audioPlayer) {
        onDispose {audioPlayer.release()}
    }

    val coroutineScope = rememberCoroutineScope()

    var currentTrack by remember {
        mutableStateOf<MediaStoreAudio?>(null)
    }

    var trackCount by remember {
        mutableIntStateOf(0)
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    var isPlaying by remember {
        mutableStateOf(false)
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
        mutableLongStateOf(0L)
    }

    fun loadAudioFiles() {
        if (isLoading) return
        isLoading = true
        var text = ""
        coroutineScope.launch {
            try {
                audioDataSource.getAudioFiles().let {
                    trackCount = it.size
                    currentTrack = it.firstOrNull()
                }
                currentTrack?.let { track ->
                    audioPlayer.setTrack(track.uri)
                    isPlaying = false
                    positionMs = 0L
                    text = "Найдено $trackCount треков"
                } ?: run {
                    audioPlayer.pause()
                    positionMs = 0L
                    isPlaying = false
                    text = "Музыка не найдена"
                }
            } catch (e: SecurityException) {
                text = "Нет доступа к музыкальным файлам"
            } finally {
                isLoading = false
                Toast.makeText(
                    context,
                    text,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        when (isGranted) {
            true -> loadAudioFiles()
            false -> {
                Toast.makeText(
                    context,
                    "Нет доступа к музыкальным файлам",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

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
                    loadAudioFiles()
                } else {
                    permissionLauncher.launch(getAudioPermission())
                }
            },
            onMenuClick = {},
            onQueueClick = {},
            modifier = Modifier.weight(1f)
        )

        TrackSection(
            title = currentTrack?.title ?: "Выберите трек",
            artist = currentTrack?.artist ?: "Неизвестный исполнитель",
            audioFormat = currentTrack?.mimeType ?: "",
            trackNumber = if (currentTrack != null) {
                1
            } else {
                0
            },
            totalTracks = trackCount,
            amplitudes = amplitudes,
            modifier = Modifier.weight(3f)
        )

        PlaybackProgressBar(
            positionMs = positionMs,
            durationMs = currentTrack?.durationMs ?: 0L,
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
            onPlayPauseClick = {
                when{
                    currentTrack == null -> {
                        Toast.makeText(
                            context,
                            "сначала загрузите музыку",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    isPlaying -> {
                        audioPlayer.pause()
                        isPlaying = false
                    }
                    else -> {
                        audioPlayer.play()
                        isPlaying = true
                    }
                }
            },
            onNextClick = {},
            modifier = Modifier.weight(1.5f)
        )
    }


}
