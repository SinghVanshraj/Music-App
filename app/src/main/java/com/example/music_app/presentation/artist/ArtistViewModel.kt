package com.example.music_app.presentation.artist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.music_app.domain.model.song.Artist
import com.example.music_app.domain.model.song.Song
import com.example.music_app.domain.usecases.artist.GetArtistSongsUseCase
import com.example.music_app.domain.usecases.artist.GetArtistsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArtistViewModel @Inject constructor(
    private val getArtistsUseCase: GetArtistsUseCase,
    private val getArtistSongsUseCase: GetArtistSongsUseCase
) : ViewModel() {
    private val _artists = MutableStateFlow<List<Artist>>(emptyList())
    val artist = _artists.asStateFlow()

    private val _songs = MutableStateFlow<List<Song>>(emptyList())
    val songs = _songs.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    init {
        loadingArtists()
    }

    fun loadingArtists() {
        viewModelScope.launch { _artists.value = getArtistsUseCase() }
    }

    fun artistSong(id: String) {
        _songs.value = emptyList()
        viewModelScope.launch {
            _loading.value = true
            _songs.value = getArtistSongsUseCase(id)
            _loading.value = false
        }
    }
}