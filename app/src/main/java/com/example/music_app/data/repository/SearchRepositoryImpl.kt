package com.example.music_app.data.repository

import com.example.music_app.domain.model.song.MusicDto
import com.example.music_app.domain.model.song.Song
import com.example.music_app.domain.repository.SearchRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.filter.TextSearchType
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SearchRepositoryImpl @Inject constructor(
    private val client: SupabaseClient
): SearchRepository {
    override suspend fun search(query: String): List<Song> {
        if(query.isBlank()) return emptyList()

        val result =  client.from("music")
            .select(
                Columns.raw("id,name,movie,genre,media(audio_url,image_url),music_singers(singers(name))")
            ) {
                filter {
                    textSearch(
                        column = "search_vector",
                        query = query.trim(),
                        config = "english",
                        textSearchType = TextSearchType.WEBSEARCH
                        )
                }
            }
            .decodeList<MusicDto>()
        return result.map { it.toDomain() }
    }
}