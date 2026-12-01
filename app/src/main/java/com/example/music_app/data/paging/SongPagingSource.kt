package com.example.music_app.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.music_app.domain.model.song.MusicDto
import com.example.music_app.domain.model.song.Song
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import kotlin.coroutines.cancellation.CancellationException

class SongPagingSource(
    private val client: SupabaseClient
): PagingSource<Int, Song>() {
    private val columns = Columns.raw(
        "id,name, movie, genre,media(image_url,audio_url),music_singers(singers(name))"
    )

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int,Song> {
        val offset = params.key ?: 0
        val limit = params.loadSize
        return try {
            val songs = client.from("music")
                .select(columns) {
                    order("name", Order.ASCENDING)
                    order("id", Order.ASCENDING)
                    range(offset.toLong()..(offset + limit + 1).toLong())
                }
                .decodeList<MusicDto>()
                .map { it.toDomain() }
            LoadResult.Page(
                data = songs,
                prevKey = null,
                nextKey = if (songs.size < limit) null else offset + limit
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Song>): Int? {
        return state.anchorPosition?.let { anchor -> maxOf(0, anchor - state.config.initialLoadSize / 2) }
    }
}