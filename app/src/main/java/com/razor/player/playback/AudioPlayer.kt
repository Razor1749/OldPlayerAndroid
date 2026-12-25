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
                val state = when(playbackState){

                    Player.STATE_IDLE -> "STATE_IDLE"

                    Player.STATE_BUFFERING -> "STATE_BUFFERING"

                    Player.STATE_READY -> "STATE_READY"

                    Player.STATE_ENDED -> "STATE_ENDED"

                    else -> "STATE_UNKNOWN"
                }
                Log.d("AudioPlayer", state)
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                Log.d("AudioPlayer", "fun onIsPlayingChange: $isPlaying")
            }

            override fun onEvents(
                player: Player,
                events: Player.Events
            ) {
                Log.d("AudioPlayer", "playWhenReady: ${player.playWhenReady}")
                Log.d("AudioPlayer", "playbackSuppressionReason: ${player.playbackSuppressionReason}")
                Log.d("AudioPlayer", "volume: ${player.volume}")
                Log.d("AudioPlayer", "duration: ${player.duration}")
                Log.d("AudioPlayer", "currentPosition: ${player.currentPosition}")
            }

            override fun onPlayerError(error: PlaybackException) {
                Log.d("AudioPlayer", error.errorCodeName)
            }
        }
        )
    }

    fun setTrack(uri: Uri): Unit {
        val mediaItem = MediaItem.fromUri(uri)
        player.let {
            it.pause()
            it.setMediaItem(mediaItem)
            it.prepare()
        }
        Log.d("AudioPlayer", "fun setTrack $uri")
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