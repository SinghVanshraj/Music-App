//package com.example.music_app.domain.repository
//
//
//import com.example.music_app.domain.model.Playlist
//import com.example.music_app.domain.model.Song
//import kotlinx.coroutines.flow.Flow
//import kotlinx.coroutines.flow.flow
//
//class MusicRepository {
//
//    private val sampleSongs = listOf(
//        Song("1", "Midnight City", "M83", "Hurry Up, We're Dreaming", "4:03", isLiked = true),
//        Song("2", "Starboy", "The Weeknd", "Starboy", "3:50", isLiked = true),
//        Song("3", "Get Lucky", "Daft Punk", "Random Access Memories", "4:08", isLiked = false),
//        Song("4", "Blinding Lights", "The Weeknd", "After Hours", "3:20", isLiked = true)
//    )
//
//    fun getTrendingSongs(): Flow<List<Song>> = flow {
//        emit(sampleSongs)
//    }
//
//    fun searchCatalog(query: String): Flow<List<Song>> = flow {
//        val filtered = sampleSongs.filter {
//            it.title.contains(query, ignoreCase = true) || it.artist.contains(query, ignoreCase = true)
//        }
//        emit(filtered)
//    }
//
//    fun getUserPlaylists(): Flow<List<Playlist>> = flow {
//        emit(
//            listOf(
//                Playlist("1", "Chill Hits", 12, "Alex"),
//                Playlist("2", "Workout Beats", 24, "Alex")
//            )
//        )
//    }
//}