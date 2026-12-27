package com.razor.player.ui.screens.player

import androidx.lifecycle.ViewModel
import com.razor.player.domain.repository.MusicRepository
import com.razor.player.playback.AudioPlayer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.isActive
import kotlinx.coroutines.Job
import androidx.core.net.toUri
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds


internal class PlayerViewModel(
    private val musicRepository: MusicRepository,
    private val audioPlayer: AudioPlayer
) : ViewModel() {
    private val _uiState = MutableStateFlow(PlayerUiState())
    val uiState: StateFlow<PlayerUiState>
        get() = _uiState.asStateFlow()

    private var progressJob: Job? = null

    init {
        audioPlayer.onPlayingChanged = { playing ->
            _uiState.update { state ->
                state.copy(isPlaying = playing)
            }
            if (_uiState.value.isPlaying) {
                startProgressUpdates()
            } else {
                stopProgressUpdates()
            }
        }
        audioPlayer.onTrackChanged = { index ->
            _uiState.update { state ->
                state.copy(
                    currentTrackIndex = index,
                    hasEnded = false,
                    positionMs = 0L
                )
            }
        }
        audioPlayer.onPlaybackEnded = {
            _uiState.update { state ->
                state.copy(
                    hasEnded = true,
                    isPlaying = false
                )
            }
        }
        audioPlayer.onPlaybackError = { error ->
            _uiState.update { state ->
                state.copy(
                    errorMessage = "Ошибка воспроизведения файла $error",
                    isPlaying = false
                )
            }
        }
    }

    private fun startProgressUpdates() {
        progressJob?.cancel()
        progressJob = viewModelScope.launch {
            while (isActive) {
                val newPosition = audioPlayer.getCurrentPosition()
                _uiState.update { state ->
                    state.copy(positionMs = newPosition)
                }
                delay(250.milliseconds)
            }
        }
    }

    private fun stopProgressUpdates() {
        progressJob?.cancel()
        progressJob = null
        val currentPosition = audioPlayer.getCurrentPosition()
        _uiState.update { state ->
            state.copy(positionMs = currentPosition)
        }
    }

    fun togglePlayPause() {
        val state = _uiState.value

        when {
            state.currentTrack == null -> {
                _uiState.update { oldState ->
                    oldState.copy(errorMessage = "Сначала загрузите музыку")
                }
            }

            state.hasEnded -> {
                audioPlayer.restartPlaylist()
                _uiState.update { oldState ->
                    oldState.copy(hasEnded = false)
                }
            }

            state.isPlaying -> {
                audioPlayer.pause()
            }

            else -> {
                audioPlayer.play()
            }
        }
    }

    fun nextTrack() {
        audioPlayer.next()
    }

    fun previousTrack() {
        audioPlayer.previous()
        _uiState.update { state ->
            state.copy(
                positionMs = audioPlayer.getCurrentPosition(),
                hasEnded = false
            )
        }
    }

    fun seekTo(newPositionMs: Long) {
        audioPlayer.seekTo(newPositionMs)
        _uiState.update { state ->
            state.copy(
                positionMs = audioPlayer.getCurrentPosition(),
                hasEnded = if (newPositionMs < audioPlayer.getDuration()) {
                    false
                } else {
                    state.hasEnded
                }
            )
        }
    }

    fun clearError() {
        _uiState.update { state ->
            state.copy(errorMessage = null)
        }
    }

    fun toggleShuffle(): Unit {
        _uiState.update { state ->
            state.copy(isShuffleEnabled = !state.isShuffleEnabled)
        }
    }

    fun toggleFavorite(): Unit {
        _uiState.update { state ->
            state.copy(isFavorite = !state.isFavorite)
        }
    }

    fun toggleRepeat(): Unit {
        _uiState.update { state ->
            state.copy(isRepeatEnabled = !state.isRepeatEnabled)
        }
    }

    fun loadTracks(
    ) {
        if (_uiState.value.isLoading) return
        _uiState.update { state ->
            state.copy(isLoading = true, errorMessage = null)
        }

        viewModelScope.launch {

            try {
                val tracks = musicRepository.getTracks()
                _uiState.update { state ->
                    state.copy(
                        tracks = tracks,
                        currentTrackIndex = 0,
                        positionMs = 0L,
                        hasEnded = false
                    )
                }
                audioPlayer.setPlaylist(tracks.map { it.uri.toUri() })

            } catch (e: SecurityException) {
                _uiState.update { state ->
                    state.copy(errorMessage = "Нет доступа к музыкальным файлам: $e")
                }

            } finally {
                _uiState.update { state ->
                    state.copy(isLoading = false)
                }
            }
        }
    }

    override fun onCleared() {
        progressJob?.cancel()
        audioPlayer.onPlaybackEnded = null
        audioPlayer.onTrackChanged = null
        audioPlayer.onPlayingChanged = null
        audioPlayer.onPlaybackError = null
        audioPlayer.release()
        super.onCleared()
    }
}
