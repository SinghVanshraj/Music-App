package com.example.music_app.data.repository

import android.util.Log
import com.example.music_app.data.remote.MusicColumns
import com.example.music_app.domain.model.MusicEmbedrow
import com.example.music_app.domain.model.Playlist
import com.example.music_app.domain.model.PlaylistInsert
import com.example.music_app.domain.model.PlaylistRow
import com.example.music_app.domain.model.PlaylistSongInsert
import com.example.music_app.domain.model.Song
import com.example.music_app.domain.model.requiredSignedIn
import com.example.music_app.domain.repository.auth.PlaylistRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.status.SessionStatus
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class PlaylistRepositoryImpl @Inject constructor(
    private val client: SupabaseClient
): PlaylistRepository {
    private val _playList = MutableStateFlow<List<Playlist>>(emptyList())
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    init {
        scope.launch {
            client.auth.sessionStatus.collect {status ->
                when(status) {
                    is SessionStatus.Authenticated -> refresh()
                    is SessionStatus.NotAuthenticated -> _playList.value = emptyList()
                    else -> Unit
                }
            }
        }
    }

    override fun observePlayList(): Flow<List<Playlist>> =_playList.asStateFlow()

    private suspend fun refresh() {
        runCatching {
            client.from("playlists")
                .select(Columns.raw("id,name,playlist_songs(count)")) {
                    order("created_at", Order.DESCENDING)
                }
                .decodeList<PlaylistRow>()
                .map { it.toDomain() }
        }.onSuccess { _playList.value = it }
            .onFailure { Log.e("Playlists", "refresh failed", it) }
    }

    override suspend fun create(name: String): Result<Playlist> = runCatching {
        client.requiredSignedIn()
        val row = client.from("playlists")
            .insert(PlaylistInsert(name.trim())) { select(Columns.raw("id,name")) }
            .decodeSingle<PlaylistRow>()
        refresh()
        row.toDomain()
    }

    override suspend fun delete(playlistId: String): Result<Unit> {
        return runCatching {
            client.requiredSignedIn()
            client.from("playlists").delete { filter { eq("id",playlistId) } }
            refresh()
        }
    }

    override suspend fun addSong(
        playlistId: String,
        musicId: String
    ): Result<Unit> {
        return runCatching {
            client.requiredSignedIn()
            try {
                client.from("playlist_songs").insert(PlaylistSongInsert(playlistId, musicId))
            } catch (e: Exception) {
                if (e.message?.contains("duplicate", ignoreCase = true) == true) {
                    throw IllegalStateException("Already in this playlist")
                }
                throw e
            }
            refresh()
        }
    }

    override suspend fun removeSongs(
        playlistId: String,
        musicId: String
    ): Result<Unit> {
        return runCatching {
            client.requiredSignedIn()
            try {
                client.from("playlist_song").delete { filter {
                    eq("playlist_id", playlistId)
                    eq("music_id", musicId)
                } }
            } catch (e: Exception) {
                if (e.message?.contains("duplicate", ignoreCase = true) == true) {
                    throw IllegalStateException("Already in this playlist")
                }
                throw e
            }
            refresh()
        }
    }

    override suspend fun getPlayList(playlistId: String): List<Song> {
        return runCatching {
            client.from("playlist_song")
                .select(Columns.raw("music(${MusicColumns.FIELDS}")) {
                    filter { eq("playlist_id", playlistId)
                    }
                    order("added_at", Order.ASCENDING)
                }
                .decodeList<MusicEmbedrow>()
                .map { it.music.toDomain() }
        }.getOrElse { Log.e("Playlists", "songs failed", it); emptyList() }
    }
}