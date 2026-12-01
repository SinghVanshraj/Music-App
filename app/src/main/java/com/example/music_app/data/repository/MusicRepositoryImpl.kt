package com.example.music_app.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.music_app.data.paging.SongPagingSource
import com.example.music_app.data.remote.MusicColumns
import com.example.music_app.domain.model.song.LikeInsertDto
import com.example.music_app.domain.model.song.MusicDto
import com.example.music_app.domain.model.song.RandomMusicParams
import com.example.music_app.domain.model.song.Song
import com.example.music_app.domain.repository.MusicRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.rpc
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MusicRepositoryImpl @Inject constructor(private val client: SupabaseClient): MusicRepository {
    override fun getSongs(): Flow<PagingData<Song>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            prefetchDistance = 5,
            enablePlaceholders = false
        ),
        pagingSourceFactory = { SongPagingSource(client) }
    ).flow

    override suspend fun toggleLike(musicId: String, like: Boolean): Result<Unit> =
        runCatching {
            val likes = client.from("likes")
            if(like) {
                likes.insert(LikeInsertDto(musicId))
            } else {
                likes.delete { filter { eq("musicId", musicId) } }
            }
            Unit
        }

    override suspend fun getRandomSongs(
        excludeId: String,
        limit: Int
    ): List<Song> {
        return client.postgrest
            .rpc("random_music", RandomMusicParams(excludeId,limit)) {
                select(MusicColumns.WITH_RELATIONS)
            }
            .decodeList<MusicDto>()
            .map { it.toDomain() }
            .filter { it.audioUrl != null }
    }
}