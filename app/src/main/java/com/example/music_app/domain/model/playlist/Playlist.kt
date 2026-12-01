package com.example.music_app.domain.model.playlist

import com.example.music_app.domain.model.song.MusicDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Playlist(
    val id: String,
    val title: String,
    val songCount: Int
)

@Serializable data class LikeRow(@SerialName("music_id") val musicId: String)
@Serializable data class MusicEmbedrow(val music: MusicDto)
@Serializable data class CountRow(val count: Int)

@Serializable
data class PlaylistRow(
    val id: String,
    val name: String,
    @SerialName("playlist_songs") val playlistSongs: List<CountRow> = emptyList()
) {
    fun toDomain() = Playlist(id, name, playlistSongs.firstOrNull()?.count ?: 0)
}

@Serializable data class PlaylistInsert(val name: String)

@Serializable
data class PlaylistSongInsert(
    @SerialName("playlist_id") val playlistId: String,
    @SerialName("music_id") val musicId: String
)