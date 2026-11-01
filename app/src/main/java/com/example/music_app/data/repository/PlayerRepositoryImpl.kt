package com.example.music_app.data.repository

import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import com.example.music_app.data.remote.MediaControllerManager
import com.example.music_app.domain.model.RepeatMode
import com.example.music_app.domain.model.Song
import com.example.music_app.domain.repository.auth.LastSongsRepository
import com.example.music_app.domain.repository.auth.PlayerRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.guava.await
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.collections.emptyList

@Singleton
class PlayerRepositoryImpl @Inject constructor(
    private val controllerManager: MediaControllerManager,
    private val repository: LastSongsRepository
): PlayerRepository {

    private val _currentSong = MutableStateFlow<Song?>(null)
    private val _isPlaying = MutableStateFlow(false)
    private val _isDuration = MutableStateFlow(0L)
    private var playlist: List<Song> = emptyList()
    private val _repeatMode = MutableStateFlow(RepeatMode.OFF)
    private val _upNext = MutableStateFlow<List<Song>>(emptyList())
    val scope = CoroutineScope(SupervisorJob()+ Dispatchers.IO)
    private var listenerAttached = false

    private fun Song.toMediaItem(): MediaItem = MediaItem.Builder()
        .setMediaId(id)
        .setUri(audioUrl)
        .setMediaMetadata(
            MediaMetadata.Builder()
                .setTitle(title)
                .setArtist(artist)
                .apply{ imageUrl?.let { setArtworkUri(android.net.Uri.parse(it))} }
                .build()
        ).build()
    override suspend fun play(song: Song) {
        val controller = getController()
        playlist = listOf(song)
        _isDuration.value = 0L

        controller.setMediaItem(song.toMediaItem())
        controller.prepare()
        controller.play()

        _currentSong.value = song
        _upNext.value = emptyList()
    }

    override suspend fun appendQueue(
        anchorSongId: String,
        songs: List<Song>
    ) {
        if(playlist.firstOrNull()?.id != anchorSongId) return

        val known = playlist.map { it.id }.toSet()
        val fresh = songs.filter { it.audioUrl != null && it.id !in known }
        if(fresh.isEmpty()) return

        val controller = getController()
        playlist = playlist + fresh
        controller.addMediaItems(fresh.map { it.toMediaItem() })
        syncFromController(controller)
    }

    override suspend fun playFromQueue(song: Song) {
        val index = playlist.indexOfFirst { it.id == song.id }
        if(index < 0) return
        val controller = getController()
        controller.seekToDefaultPosition(index)
        controller.play()
    }

    override suspend fun skipToNext() {
        val c = getController()
        c.seekToNextMediaItem()
    }

    override suspend fun skipToPrevious() {
        val c = getController()
        if(c.currentPosition > 3000) c.seekTo(0) else c.seekToPreviousMediaItem()
    }

    override suspend fun pause() {
        val controller = getController()

        controller.pause()
        _isPlaying.value = false
    }

    override suspend fun resume() {
        val controller = getController()

        controller.play()
        _isPlaying.value = true
    }

    override suspend fun stop() = clearSession(getController())

    override suspend fun togglePlayPause() {
        val controller = getController()

        if(controller.isPlaying) {
            controller.pause()
            _isPlaying.value = false
        }else {
            controller.play()
            _isPlaying.value = true
        }
    }

    override suspend fun seekTo(position: Long) {
        getController().seekTo(position)
    }

    override fun isPlaying(): Flow<Boolean> {
        return _isPlaying.asStateFlow()
    }

    override fun currentSong(): Flow<Song?> {
        return _currentSong.asStateFlow()
    }

    override fun upNext(): Flow<List<Song>> = _upNext.asStateFlow()

    override fun currentProgress(): Flow<Long> = flow {
        while (true) {
            val controller = getController()
            if(controller.isPlaying) {
                emit(controller.currentPosition)
                delay(500.milliseconds)
            } else {
                emit(controller.currentPosition)
                delay(1000.milliseconds)
            }
        }
    }

    override fun duration(): Flow<Long> {
        return _isDuration.asStateFlow()
    }

    override fun repeatMode(): Flow<RepeatMode> = _repeatMode.asStateFlow()

    override suspend fun cycleRepeatMode() {
        val c = getController()
        c.repeatMode = when(c.repeatMode) {
            Player.REPEAT_MODE_OFF -> Player.REPEAT_MODE_ALL
            Player.REPEAT_MODE_ALL -> Player.REPEAT_MODE_ONE
            else -> Player.REPEAT_MODE_OFF
        }
    }

    override suspend fun playAll(
        songs: List<Song>,
        startIndex: Int
    ) {
        val playable = songs.filter { it.audioUrl != null }
        if(playable.isEmpty()) return
        val tapped = songs.getOrNull(startIndex)
        val start = playable.indexOfFirst { it.id == tapped?.id }.coerceAtLeast(0)

        val controller = getController()
        playlist = playable
        _isDuration.value = 0L
        controller.setMediaItems(playable.map { it.toMediaItem() }, start, 0L)
        controller.prepare()
        controller.play()
        syncFromController(controller)
    }

    private suspend fun getController(): MediaController {
        val controller = controllerManager.getController().await()
        attachListenerOnce(controller)
        return controller
    }

    private fun refreshDuration(controller: MediaController) {
        val d = controller.duration
        _isDuration.value = if(d == C.TIME_UNSET || d == 0L) 0L else d
    }

    private fun attachListenerOnce(controller: MediaController) {
        if(listenerAttached) {
            return
        }

        listenerAttached = true
        controller.addListener(object: Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                _isPlaying.value = isPlaying
            }

            override fun onMediaMetadataChanged(mediaMetadata: MediaMetadata) = refreshDuration(controller)

            override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
                if(mediaItem == null) return
                syncFromController(controller)
                refreshDuration(controller)

                if(reason == Player.MEDIA_ITEM_TRANSITION_REASON_AUTO || reason == Player.MEDIA_ITEM_TRANSITION_REASON_SEEK) {
                    playlist.getOrNull(controller.currentMediaItemIndex)?.let { song ->
                        scope.launch { runCatching { repository.record(song) } }
                    }
                }
            }

            override fun onRepeatModeChanged(repeatMode: Int) {
                _repeatMode.value = when(repeatMode) {
                    Player.REPEAT_MODE_OFF -> RepeatMode.ALL
                    Player.REPEAT_MODE_ONE -> RepeatMode.ONE
                    else -> RepeatMode.OFF
                }
            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                if(playbackState == Player.STATE_READY) {
                    refreshDuration(controller)
                } else if(playbackState == Player.STATE_ENDED) {
                    clearSession(controller)
                }
            }
        })
    }

    private fun syncFromController(controller: MediaController) {
        val index = controller.currentMediaItemIndex
        _currentSong.value = playlist.getOrNull(index)
        _upNext.value = if (index >= 0) playlist.drop(index + 1) else emptyList()
    }

    private fun clearSession(controller: MediaController) {
        controller.stop()
        controller.clearMediaItems()
        playlist = emptyList()

        _currentSong.value = null
        _upNext.value = emptyList()
        _isDuration.value = 0L
    }


}