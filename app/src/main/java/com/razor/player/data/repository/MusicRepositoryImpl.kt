package com.razor.player.data.repository

import com.razor.player.data.local.mediastore.MediaStoreAudioDataSource
import com.razor.player.data.mapper.toTrack
import com.razor.player.domain.model.Track
import com.razor.player.domain.repository.MusicRepository

internal class MusicRepositoryImpl(
    private val audioDataSource: MediaStoreAudioDataSource
): MusicRepository {
    override suspend fun getTracks(): List<Track> {
        val tracks = audioDataSource.getAudioFiles().map{
            it.toTrack()
        }
        return tracks
    }
}