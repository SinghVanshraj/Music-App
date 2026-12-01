package com.example.music_app.data.repository

import android.util.Log
import com.example.music_app.data.remote.MusicColumns
import com.example.music_app.domain.model.song.Artist
import com.example.music_app.domain.model.playlist.MusicEmbedrow
import com.example.music_app.domain.model.song.SingerRow
import com.example.music_app.domain.model.song.Song
import com.example.music_app.domain.repository.ArtistRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import javax.inject.Inject

class ArtistRepositoryImpl @Inject constructor(
    private val client: SupabaseClient
): ArtistRepository {
    override suspend fun getArtists(): List<Artist> = runCatching {
        client.from("singers")
            .select(Columns.raw("id,name,about,image_url,music_singers(count)")) {
                order("name", Order.ASCENDING)
            }
            .decodeList<SingerRow>()
            .map { it.toDomain() }
    }.getOrElse { Log.e("Artists", "load failed", it); emptyList() }

    override suspend fun getArtistSongs(id: String): List<Song> = runCatching {
        client.from("music_singers")
            .select(Columns.raw("music(${MusicColumns.FIELDS})")) {
                filter { eq("singer_id", id) }
            }
            .decodeList<MusicEmbedrow>()
            .map { it.music.toDomain() }
            .sortedBy { it.title.lowercase() }
    }.getOrElse { Log.e("Artists", "songs failed", it); emptyList() }

}