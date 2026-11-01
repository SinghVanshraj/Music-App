package com.example.music_app.domain.model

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