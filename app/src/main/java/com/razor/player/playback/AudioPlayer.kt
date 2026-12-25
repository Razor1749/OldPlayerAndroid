package com.razor.player.playback

import android.content.Context
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.PlaybackException
import androidx.media3.exoplayer.ExoPlayer
import android.net.Uri
import android.util.Log

internal class AudioPlayer(context: Context) {
    private val player: ExoPlayer = ExoPlayer.Builder(context.applicationContext).build()

    var onPlayingChanged: ((Boolean) -> Unit)? = null
    var onTrackChanged: ((Int) -> Unit)? = null
    var onPlaybackEnded: (() -> Unit)? = null
    var onPlaybackError: ((String) -> Unit)? = null

    init {
        val audioAttributes = AudioAttributes.Builder().let {
            it.setUsage(C.USAGE_MEDIA)
            it.setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
            it.build()
        }

        player.let {
            it.setAudioAttributes(audioAttributes, true)
            it.setHandleAudioBecomingNoisy(true)
        }

        player.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                val state = when (playbackState) {

                    Player.STATE_IDLE -> "STATE_IDLE"

                    Player.STATE_BUFFERING -> "STATE_BUFFERING"

                    Player.STATE_READY -> "STATE_READY"

                    Player.STATE_ENDED -> {
                        onPlaybackEnded?.invoke()
                        "STATE_ENDED"
                    }

                    else -> "STATE_UNKNOWN"
                }
                Log.d("AudioPlayer", state)
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                Log.d("AudioPlayer", "fun onIsPlayingChange: $isPlaying")
                onPlayingChanged?.invoke(isPlaying)
            }

            override fun onMediaItemTransition(
                mediaItem: MediaItem?,
                reason: Int
            ) {
                mediaItem?.let {
                    onTrackChanged?.invoke(player.currentMediaItemIndex)
                }
                Log.d("AudioPlayer", "mediaItem: $mediaItem")
            }

            override fun onEvents(
                player: Player,
                events: Player.Events
            ) {
                Log.d("AudioPlayer", "playWhenReady: ${player.playWhenReady}")
                Log.d(
                    "AudioPlayer",
                    "playbackSuppressionReason: ${player.playbackSuppressionReason}"
                )
                Log.d("AudioPlayer", "volume: ${player.volume}")
                Log.d("AudioPlayer", "duration: ${player.duration}")
                Log.d("AudioPlayer", "currentPosition: ${player.currentPosition}")
            }

            override fun onPlayerError(error: PlaybackException) {
                Log.d("AudioPlayer", error.errorCodeName)
                onPlaybackError?.invoke(error.errorCodeName)
            }
        }
        )
    }

    fun setPlaylist(uris: List<Uri>): Unit {
        val mediaItems = uris.map { uri ->
            MediaItem.fromUri(uri)
        }
        player.let {
            it.pause()
            it.setMediaItems(mediaItems)
            if (mediaItems.isNotEmpty()) {
                it.prepare()
            }
        }
    }

    fun next(): Unit {
        if (player.hasNextMediaItem()) {
            player.seekToNextMediaItem()
        }
    }

    fun previous(): Unit {
        when {
            player.currentPosition > 3_000L -> {
                player.seekTo(0L)
                Log.d("AudioPlayer", "Перемотка трека до 0 секунд")
            }

            player.hasPreviousMediaItem() -> {
                player.seekToPreviousMediaItem()
                Log.d("AudioPlayer", "Предыдущий трек найден.")
            }

            else -> {
                player.seekTo(0L)
                Log.d("AudioPlayer", "Предыдущий трек не найден. Перемотка до 0 сек")
            }
        }
    }

    fun restartPlaylist(): Unit {
        if (player.mediaItemCount > 0) {
            player.seekTo(0, 0L)
        } else {
            player.seekTo(0L)
        }
        player.play()
    }

    fun seekTo(positionMs: Long): Unit {
        if (player.duration > 0L) {
            val position = positionMs.coerceIn(0L, player.duration)
            player.seekTo(position)
        }
    }

    fun getCurrentPosition(): Long {
        if (player.currentPosition > 0L) {
//            Log.d("AudioPlayer", "Возвращена текущая позиция ${player.currentPosition}")
            return player.currentPosition
        } else {
//            Log.d("AudioPlayer", "Позиция не найдена")
            return 0L
        }
    }

    fun getDuration(): Long {
        if (player.duration > 0L) {
//            Log.d("AudioPlayer", "Возвращена текущая позиция ${player.duration}")
            return player.duration
        } else {
//            Log.d("AudioPlayer", "Позиция не найдена")
            return 0L
        }
    }

    fun play() {
        player.play()
        Log.d("AudioPlayer", "fun play")
    }

    fun pause() {
        player.pause()
        Log.d("AudioPlayer", "fun pause")
    }

    fun release() {
        player.release()
        Log.d("AudioPlayer", "fun release")
    }

}