package com.example.music_app.domain.model.playlist

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PlaylistRow(
    val id: String,
    val name: String,
    @SerialName("playlist_songs") val playlistSongs: List<CountRow> = emptyList()
) {
    fun toDomain() = Playlist(id, name, playlistSongs.firstOrNull()?.count ?: 0)
}
