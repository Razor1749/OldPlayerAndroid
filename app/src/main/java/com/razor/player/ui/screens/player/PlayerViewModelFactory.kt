package com.razor.player.ui.screens.player

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.viewmodel.initializer
import com.razor.player.data.local.mediastore.MediaStoreAudioDataSource
import com.razor.player.data.repository.MusicRepositoryImpl
import com.razor.player.playback.AudioPlayer

internal fun createPlayerViewModelFactory(
    context: Context
): 	ViewModelProvider.Factory {
    val applicationContext = context.applicationContext
    return viewModelFactory {
        initializer{
            val audioDataSource = MediaStoreAudioDataSource(applicationContext.contentResolver)
            val musicRepository = MusicRepositoryImpl(audioDataSource)
            val audioPlayer = AudioPlayer(applicationContext)
            PlayerViewModel(musicRepository, audioPlayer)
        }
    }
}