package com.razor.player.data.local.mediastore

import android.net.Uri

internal data class MediaStoreAudio(
    val id: Long,
    val title: String,
    val artist: String,
    val album: String,
    val albumId: Long,
    val durationMs: Long,
    val mimeType: String,
    val uri: Uri
)

