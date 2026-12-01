package com.example.music_app.presentation.library

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.music_app.domain.model.playlist.Playlist
import com.example.music_app.domain.model.song.Song
import com.example.music_app.domain.repository.PlaylistRepository
import com.example.music_app.domain.usecases.library.AddToPlaylistUseCase
import com.example.music_app.domain.usecases.library.CreatePlaylistUseCase
import com.example.music_app.domain.usecases.library.DeletePlaylistUseCase
import com.example.music_app.domain.usecases.library.GetLikedSongsUseCase
import com.example.music_app.domain.usecases.library.GetPlaylistSongsUseCase
import com.example.music_app.domain.usecases.library.ObserveLikedIdsUseCase
import com.example.music_app.domain.usecases.library.ObservePlaylistsUseCase
import com.example.music_app.domain.usecases.library.RemoveFromPlaylistUseCase
import com.example.music_app.domain.usecases.library.ToggleLikeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class LibraryViewModel @Inject constructor(
    observeLikedIdsUseCase: ObserveLikedIdsUseCase,
    observePlaylistsUseCase: ObservePlaylistsUseCase,
    private val toggleLikeUseCase: ToggleLikeUseCase,
    private val removeFromPlaylistUseCase: RemoveFromPlaylistUseCase,
    private val getLikedSongsUseCase: GetLikedSongsUseCase,
    private val createPlaylistUseCase: CreatePlaylistUseCase,
    private val deletePlaylistUseCase: DeletePlaylistUseCase,
    private val addToPlaylistUseCase: AddToPlaylistUseCase,
    private val getPlaylistSongsUseCase: GetPlaylistSongsUseCase,
    private val repository: PlaylistRepository
): ViewModel() {
    val likedIds: StateFlow<Set<String>> = observeLikedIdsUseCase().stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5_000), emptySet())
    val playlist: StateFlow<List<Playlist>> = observePlaylistsUseCase().stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5_000), emptyList())
    private val _likedSongs = MutableStateFlow<List<Song>>(emptyList())
    val likedSongs = _likedSongs.asStateFlow()

    private val _playlists = MutableStateFlow<List<Song>>(emptyList())
    val playlists = _playlists.asStateFlow()

    private val _messages = Channel<String>(Channel.BUFFERED)
    val message = _messages.receiveAsFlow()
    init {
        viewModelScope.launch {
            likedIds.collect { loadLikedSongs() }
        }
    }
    private fun say(text: String) { _messages.trySend(text) }
    private fun Throwable.text() = message ?: "Something went wrong"

    fun toggleLike(id: String) { viewModelScope.launch { toggleLikeUseCase(id).onFailure { say(it.text()) } } }

    fun loadLikedSongs() = viewModelScope.launch { _likedSongs.value = getLikedSongsUseCase() }

    fun loadPlaylistSongs(id: String) {
        viewModelScope.launch {
            android.util.Log.d("Playlists", "VM load id=$id")
            val songs = getPlaylistSongsUseCase(id)
            android.util.Log.d("Playlists", "VM got ${songs.size} songs")
            _playlists.value = songs
        }
    }

    fun createPlayList(name: String) {
        viewModelScope.launch {
            createPlaylistUseCase(name)
                .onSuccess { say("Created \"${name}\"") }
                .onFailure { say(it.text()) }
        }
    }

    fun createPlaylistAndAdd(name: String, song: Song) {
        viewModelScope.launch {
            createPlaylistUseCase(name)
                .onSuccess { p->
                    addToPlaylistUseCase(p.id, song.id)
                        .onSuccess { say("Added to \"${name}\"") }
                        .onFailure { say(it.text()) }
                }
                .onFailure { say(it.text()) }
        }
    }

    fun addToPlaylist(playlistId: Playlist, song: Song) = viewModelScope.launch {
        addToPlaylistUseCase(playlistId.id, song.id)
            .onSuccess { say("Added to \"${playlistId.title}\"") }
            .onFailure { say(it.text()) }
    }

    fun removeFromPlaylist(playlistId: String, song: Song) = viewModelScope.launch {
        removeFromPlaylistUseCase(playlistId, song.id)
            .onSuccess { loadPlaylistSongs(playlistId) }
            .onFailure { say(it.text()) }
    }

    fun deletePlaylist(playlistId: String) = viewModelScope.launch {
        deletePlaylistUseCase(playlistId).onFailure { say(it.text()) }
    }
}