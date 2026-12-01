package com.example.music_app.domain.model.playlist

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PlaylistSongInsert(
    @SerialName("playlist_id") val playlistId: String,
    @SerialName("music_id") val musicId: String
)
