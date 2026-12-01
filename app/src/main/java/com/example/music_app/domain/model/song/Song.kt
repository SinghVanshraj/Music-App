package com.example.music_app.domain.model.song

import com.example.music_app.domain.model.playlist.CountRow
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class Song(
    val id: String,
    val title: String,
    val movie: String,
    val genre: String?,
    val singers: List<String>,
    val imageUrl: String?,
    val audioUrl: String?
) {
    val artist: String
        get() = singers.joinToString(", ").ifEmpty { "Unknown artist" }
}



@Serializable
data class MusicDto(
    val id: String,
    val name: String,
    val movie: String,
    val genre: String? = null,
    val media: MediaDto? = null,
    @SerialName("music_singers") val musicSingers: List<MusicSingerDto> = emptyList()
) {
    fun toDomain() = Song(
        id = id,
        title = name,
        movie = movie,
        genre = genre,
        singers = musicSingers.mapNotNull { it.singers?.name },
        imageUrl = media?.imageUrl,
        audioUrl = media?.audioUrl
    )
}
@Serializable
data class MediaDto(
    @SerialName("audio_url") val audioUrl: String,
    @SerialName("image_url") val imageUrl: String,
)
@Serializable
data class MusicSingerDto(val singers: SingerNameDto? = null)

@Serializable
data class SingerNameDto(val name: String)
@Serializable
data class LikeInsertDto(
    @SerialName("music_id") val musicId: String
)

//@Serializable
//data class RandomMusicParams(
//    @SerialName("exclude_id") val excludeId: String,
//    val limit: Int
//)

@Serializable
data class RandomMusicParams(
    @SerialName("exclude_id") val excludeId: String,
    @SerialName("lim") val lim: Int
)

enum class RepeatMode { OFF, ONE, ALL}

data class Review(
    val id: String,
    val author: String,
    val rating: Int,
    val text: String,
    val date: String,
    val isMine: Boolean
)

data class Artist(
    val id: String,
    val name: String,
    val about: String?,
    val imageUrl: String?,
    val songCount: Int
)

data class Album(
    val name: String,
    val songs: List<Song>,
    val coverUrl: String?
)

@Serializable
data class SingerRow(
    val id: String,
    val name: String,
    val about: String?,
    @SerialName("image_url") val imageUrl: String? = null,
    @SerialName("music_singers") val musicSingers: List<CountRow> = emptyList()
) {
    fun toDomain() = Artist(
        id, name, about, imageUrl, musicSingers.firstOrNull()?.count ?: 0
    )
}