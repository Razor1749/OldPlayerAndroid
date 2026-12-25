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
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlin.time.Duration.Companion.milliseconds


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

    val coroutineScope = rememberCoroutineScope()

    var audioFiles: List<MediaStoreAudio> by remember {
        mutableStateOf(emptyList<MediaStoreAudio>())
    }

    var currentTrackIndex: Int by remember {
        mutableIntStateOf(0)
    }

    val currentTrack = audioFiles.getOrNull(currentTrackIndex)

    val trackCount = audioFiles.size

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

    var hasEnded by remember {
        mutableStateOf(false)
    }

    DisposableEffect(audioPlayer) {
        audioPlayer.onPlayingChanged = { playing -> isPlaying = playing }
        audioPlayer.onTrackChanged = { index ->
            currentTrackIndex = index
            hasEnded = false
            positionMs = 0L
        }
        audioPlayer.onPlaybackEnded = {
            hasEnded = true
            isPlaying = false
        }
        audioPlayer.onPlaybackError = { errorMessage ->
            isPlaying = false
            Toast.makeText(
                context,
                "Ошибка воспроизведения $errorMessage",
                Toast.LENGTH_LONG
            ).show()
        }
        onDispose {
            audioPlayer.onPlaybackError = null
            audioPlayer.onPlaybackEnded = null
            audioPlayer.onTrackChanged = null
            audioPlayer.onPlayingChanged = null
            audioPlayer.release()
        }
    }

    LaunchedEffect(audioPlayer, isPlaying, currentTrackIndex) {
        positionMs = audioPlayer.getCurrentPosition()
        if (isPlaying) {
            while (isActive) {
                delay(250L.milliseconds)
                positionMs = audioPlayer.getCurrentPosition()
            }
        }
    }

    fun loadAudioFiles() {
        if (isLoading) return
        isLoading = true
        var text = ""
        coroutineScope.launch {
            try {
                audioFiles = audioDataSource.getAudioFiles()
                currentTrackIndex = 0
                positionMs = 0L
                audioPlayer.setPlaylist(audioFiles.map { it.uri })
                hasEnded = false
                text = when {
                    audioFiles.isEmpty() -> {
                        "Музыка не найдена"
                    }

                    else -> {
                        "Найдено ${audioFiles.size} track"
                    }
                }
            } catch (e: SecurityException) {
                text = "Нет доступа к музыкальным файлам"
            } finally {
                isLoading = false
            }
            Toast.makeText(
                context,
                text,
                Toast.LENGTH_SHORT
            ).show()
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
                currentTrackIndex + 1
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
            onSeek = { newPositionMs ->
                audioPlayer.seekTo(newPositionMs)
                positionMs = newPositionMs
                if (newPositionMs < audioPlayer.getDuration()) {
                    hasEnded = false
                }
            },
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
            onPreviousClick = { audioPlayer.previous() },
            onPlayPauseClick = {
                when {
                    currentTrack == null -> {
                        Toast.makeText(
                            context,
                            "сначала загрузите музыку",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    hasEnded -> {
                        audioPlayer.restartPlaylist()
                        hasEnded = false
                    }

                    isPlaying -> {
                        audioPlayer.pause()

                    }

                    else -> {
                        audioPlayer.play()

                    }
                }
            },
            onNextClick = { audioPlayer.next() },
            modifier = Modifier.weight(1.5f)
        )
    }


}
