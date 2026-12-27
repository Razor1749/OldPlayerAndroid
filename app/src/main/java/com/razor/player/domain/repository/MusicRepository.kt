package com.razor.player.domain.repository

import com.razor.player.domain.model.Track


internal interface MusicRepository{

    suspend fun getTracks(): List<Track>

}