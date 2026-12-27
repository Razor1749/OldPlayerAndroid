package com.razor.player.data.mapper

import com.razor.player.data.local.mediastore.MediaStoreAudio
import com.razor.player.domain.model.Track

internal fun MediaStoreAudio.toTrack(): Track{
    return Track(
        id = this.id,
        title = this.title,
        artist = this.artist,
        album = this.album,
        albumId = this.albumId,
        durationMs = this.durationMs,
        mimeType = this.mimeType,
        uri = this.uri.toString()
    )
}
