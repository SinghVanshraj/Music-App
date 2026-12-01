package com.example.music_app.data.repository

import android.util.Log
import com.example.music_app.data.remote.MusicColumns
import com.example.music_app.domain.model.song.LikeInsertDto
import com.example.music_app.domain.model.playlist.LikeRow
import com.example.music_app.domain.model.playlist.MusicEmbedrow
import com.example.music_app.domain.model.song.Song
import com.example.music_app.domain.model.auth.NotSignedInException
import com.example.music_app.domain.repository.LikesRepository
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
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LikesRepositoryImpl @Inject constructor(
    private val client: SupabaseClient
): LikesRepository {
    private val _likedIds = MutableStateFlow<Set<String>>(emptySet())
    private val scope = CoroutineScope(SupervisorJob()+ Dispatchers.IO)
    init {
        scope.launch {
            client.auth.sessionStatus.collect { status ->
                when(status) {
                    is SessionStatus.Authenticated -> refresh()
                    is SessionStatus.NotAuthenticated -> _likedIds.value = emptySet()
                    else -> Unit
                }
            }
        }
    }
    override fun observeLikedIds(): Flow<Set<String>> = _likedIds.asStateFlow()

    private suspend fun refresh() {
        runCatching {
            client.from("likes")
                .select(Columns.raw("music_id")).decodeList<LikeRow>()
        }.onSuccess { rows ->
            _likedIds.value = rows.map {
                it.musicId
            }.toSet()
        }.onFailure { Log.e("Likes", "refresh failed", it) }
    }

    override suspend fun toggle(musicId: String): Result<Boolean> {
        if(client.auth.currentSessionOrNull() == null) return Result.failure(NotSignedInException())

        val wasLiked = musicId in _likedIds.value
        _likedIds.update { if(wasLiked) it - musicId else it + musicId }

        return runCatching {
            if(wasLiked) {
                client.from("likes").delete { filter { eq("music_id", musicId) } }
            } else {
                client.from("likes").insert(LikeInsertDto(musicId))
            }
            !wasLiked
        }.onFailure {
            Log.e("Likes", "toggle failed", it)
            _likedIds.update { if (wasLiked) it + musicId else it - musicId }
        }
    }

    override suspend fun getLikedSongs(): List<Song> = runCatching {
        client.from("likes")
            .select (Columns.raw("music(${MusicColumns.FIELDS})")) {
                order("created_at", Order.DESCENDING)
            }
            .decodeList<MusicEmbedrow>()
            .map { it.music.toDomain() }
    }.getOrElse { Log.e("Likes", "load failed", it); emptyList() }
}