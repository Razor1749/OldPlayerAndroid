package com.razor.player.data.local.mediastore

import android.content.ContentResolver
import android.content.ContentUris
import android.net.Uri
import android.provider.MediaStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


internal class MediaStoreAudioDataSource(
    private val contentResolver: ContentResolver

) {
    private val collection = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI

    private val projection = arrayOf(
        MediaStore.Audio.Media._ID,
        MediaStore.Audio.Media.TITLE,
        MediaStore.Audio.Media.ARTIST,
        MediaStore.Audio.Media.ALBUM,
        MediaStore.Audio.Media.ALBUM_ID,
        MediaStore.Audio.Media.DURATION,
        MediaStore.Audio.Media.MIME_TYPE,
    )

    //SQL
    private val selection =
        "${MediaStore.Audio.Media.IS_MUSIC} != 0"

    //SQL
    private val sortOrder =
        "${MediaStore.Audio.Media.TITLE} ASC"

    suspend fun getAudioFiles(): List<MediaStoreAudio> {
        return withContext(Dispatchers.IO) {
            val audioFiles = mutableListOf<MediaStoreAudio>()
            contentResolver.query(
                collection,
                projection,
                selection,
                null,
                sortOrder
            )?.use { cursor ->
                val idColumnIndex: Int =
                    cursor.getColumnIndexOrThrow(MediaStore.Audio.Media._ID)
                val titleColumnIndex: Int =
                    cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE)
                val artistColumnIndex: Int =
                    cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST)
                val albumColumnIndex: Int =
                    cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM)
                val albumIdColumnIndex: Int =
                    cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM_ID)
                val durationColumnIndex: Int =
                    cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DURATION)
                val mimeTypeColumnIndex: Int =
                    cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.MIME_TYPE)

                while (cursor.moveToNext()) {
                    val id = cursor.getLong(idColumnIndex)
                    val albumId = cursor.getLong(albumIdColumnIndex)
                    val durationMs = cursor.getLong(durationColumnIndex)
                    val title = cursor.getString(titleColumnIndex) ?: ""
                    val artist = cursor.getString(artistColumnIndex) ?: ""
                    val album = cursor.getString(albumColumnIndex) ?: ""
                    val mimeType = cursor.getString(mimeTypeColumnIndex) ?: ""
                    val uri: Uri = ContentUris.withAppendedId(collection, id)
                    audioFiles.add(
                        MediaStoreAudio(
                            id = id,
                            title = title,
                            artist = artist,
                            album = album,
                            albumId = albumId,
                            durationMs = durationMs,
                            mimeType = mimeType,
                            uri = uri
                        )
                    )
                }
            }
            audioFiles
        }
    }
}