package com.razor.player.ui.screens.player

import com.razor.player.domain.model.Track

internal data class PlayerUiState(
    val tracks: List<Track> = emptyList(),
    val currentTrackIndex: Int = 0,
    val isLoading: Boolean = false,
    val isPlaying: Boolean = false,
    val isShuffleEnabled: Boolean = false,
    val isFavorite: Boolean = false,
    val isRepeatEnabled: Boolean = false,
    val positionMs: Long = 0L,
    val hasEnded: Boolean = false,
    val errorMessage: String? = null,
) {
    val currentTrack: Track?
        get() = tracks.getOrNull(currentTrackIndex)
    val trackCount: Int
        get() = tracks.size
    val durationMs: Long
        get() = currentTrack?.durationMs ?: 0L

    
}
