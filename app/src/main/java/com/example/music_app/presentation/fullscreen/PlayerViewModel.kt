package com.example.music_app.presentation.fullscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.music_app.domain.model.song.Song
import com.example.music_app.domain.repository.PlayerRepository
import com.example.music_app.domain.usecases.player.LoopIsActiveUseCase
import com.example.music_app.domain.usecases.player.PlayAllUseCase
import com.example.music_app.domain.usecases.player.PlayFromQueueUseCase
import com.example.music_app.domain.usecases.player.PlaySongUseCase
import com.example.music_app.domain.usecases.player.SeekToUseCase
import com.example.music_app.domain.usecases.player.SkipNextUseCase
import com.example.music_app.domain.usecases.player.SkipPreviousUseCase
import com.example.music_app.domain.usecases.player.StopPlaybackUseCase
import com.example.music_app.domain.usecases.player.TogglePlayPauseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val playerSongUseCase: PlaySongUseCase,
    private val togglePlayPauseUseCase: TogglePlayPauseUseCase,
    private val stopPlaybackUseCase: StopPlaybackUseCase,
    private val seekToUseCase: SeekToUseCase,
    private val skipNextUseCase: SkipNextUseCase,
    private val skipPreviousUseCase: SkipPreviousUseCase,
    private val playFromQueueUseCase: PlayFromQueueUseCase,
    private val loopIsActiveUseCase: LoopIsActiveUseCase,
    private val playAllUseCase: PlayAllUseCase,
    private val repository: PlayerRepository
): ViewModel() {
    val currentSong = repository.currentSong()
    val isPlaying = repository.isPlaying()
    val upNext = repository.upNext()
    val currentProgress = repository.currentProgress()
    val duration = repository.duration()
    val repeatMode = repository.repeatMode()
    fun playsong(song: Song) {
        viewModelScope.launch {
            playerSongUseCase(song)
        }
    }
    fun togglePlayPause() {
        viewModelScope.launch {
            togglePlayPauseUseCase()
        }
    }

    fun stop() {
        viewModelScope.launch { stopPlaybackUseCase() }
    }

    fun seekTo(position: Long) {
        viewModelScope.launch {
            seekToUseCase(position)
        }
    }

    fun playFromQueue(song: Song) {
        viewModelScope.launch { playFromQueueUseCase(song) }
    }

    fun skipNext() {
        viewModelScope.launch { skipNextUseCase() }
    }

    fun cycleRequestMode() {
        viewModelScope.launch { loopIsActiveUseCase() }
    }

    fun skipPrevious() {
        viewModelScope.launch { skipPreviousUseCase() }
    }

    fun playAll(songs: List<Song>, start: Int) {
        viewModelScope.launch {
            playAllUseCase(songs, start)
        }
    }
}