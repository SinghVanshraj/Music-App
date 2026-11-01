package com.example.music_app.app

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.music_app.domain.model.RepeatMode
import com.example.music_app.domain.model.Song
import com.example.music_app.presentation.artist.ArtistRow
import com.example.music_app.presentation.artist.ArtistScreen
import com.example.music_app.presentation.auth.AuthScreen
import com.example.music_app.presentation.auth.AuthViewModel
import com.example.music_app.ui.components.MiniPlayerBar
import com.example.music_app.presentation.fullscreen.FullPlayerScreen
import com.example.music_app.presentation.fullscreen.PlayerViewModel
import com.example.music_app.presentation.home.HomeScreen
import com.example.music_app.presentation.library.LibraryScreen
import com.example.music_app.presentation.profile.ProfileScreen
import com.example.music_app.presentation.queue.QueueScreen
import com.example.music_app.presentation.search.SearchScreen
import com.example.music_app.presentation.search.SearchViewModel


@Composable
fun MusicScreen(
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val authState by authViewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(authState.error) {
        authState.error?.let {
            message -> snackbarHostState.showSnackbar(message)
        authViewModel.consumeError()}
    }

    when {
        authState.isBootstrapping -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        !authState.canEnterApp -> {
            Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) {
                padding ->
                Box(modifier = Modifier.padding(padding)) {
                    AuthScreen(
                        authState.isLoading,
                        authViewModel::signIn,
                        authViewModel::signUp,
                        authViewModel::continueAsGuest
                    )
                }
            }
    }
        else -> MainAppContent(
            authViewModel::signOut,
            snackbarHostState
        )
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainAppContent(
    onSignOut: () -> Unit,
    snackbarHostState: SnackbarHostState
) {
    var currentTab by remember { mutableStateOf("home") }
    var showFullPlayer by remember { mutableStateOf(false) }

    val playerViewModel: PlayerViewModel = hiltViewModel()
    val activeSong by playerViewModel.currentSong.collectAsStateWithLifecycle(initialValue = null)
    val isPlaying by playerViewModel.isPlaying.collectAsStateWithLifecycle(initialValue = null)
    val position by playerViewModel.currentProgress.collectAsStateWithLifecycle(initialValue = 0L)
    val duration by playerViewModel.duration.collectAsStateWithLifecycle(initialValue = 0L)
    var selectedArtist by remember { mutableStateOf<String?>(null) }
    val upNext by playerViewModel.upNext.collectAsStateWithLifecycle(initialValue = emptyList())
    var showQueueSheet by remember { mutableStateOf(false) }
    var showCommentsSheet by remember { mutableStateOf(false) }
    val repeatMode by playerViewModel.repeatMode.collectAsStateWithLifecycle(initialValue = RepeatMode.OFF)

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (currentTab != "queue") {
                    Column {
                        activeSong?.let{  song ->
                            if (!showFullPlayer) {
                                MiniPlayerBar(
                                    title = song.title,
                                    artist = song.artist,
                                    isPlaying = isPlaying?: false,
                                    imageUrl = song.imageUrl ?: "",
                                    onPlayPauseToggle = { playerViewModel.togglePlayPause() },
                                    onClick = { showFullPlayer = true },
                                    onClose = { playerViewModel.stop() }
                                )
                            }
                        }

                        NavigationBar(containerColor = Color(0xFF1E1E1E)) {
                            NavigationBarItem(
                                selected = currentTab == "home",
                                onClick = { currentTab = "home" },
                                icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                                label = { Text("Home") }
                            )
                            NavigationBarItem(
                                selected = currentTab == "search",
                                onClick = { currentTab = "search" },
                                icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                                label = { Text("Search") }
                            )
                            NavigationBarItem(
                                selected = currentTab == "library",
                                onClick = { currentTab = "library" },
                                icon = { Icon(Icons.Default.LibraryMusic, contentDescription = "Library") },
                                label = { Text("Library") }
                            )
                            NavigationBarItem(
                                selected = currentTab == "profile",
                                onClick = { currentTab = "profile" },
                                icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                                label = { Text("Profile") }
                            )
                        }
                    }
                }
            },
            containerColor = Color(0xFF121212)
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                when (currentTab) {
                    "home" -> HomeScreen(
                        onSongClick = { showFullPlayer = true },
                        onSongSelected = { song ->
                            playerViewModel.playsong(song)
                            showFullPlayer = true
                        },
                        onPlaylistClick = { currentTab = "library" },
                        onProfileClick = { currentTab = "profile" }
                    )
                    "search" -> {
                        val viewModel: SearchViewModel = androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel()
                        SearchScreen(viewModel, onClick = {song ->
                            playerViewModel.playsong(song)
                            showFullPlayer = true
                        })
                    }
                    "artist" -> {
                        selectedArtist?.let { artistName ->
                            ArtistScreen(
                                artistName = artistName,
                                onBackClick = {
                                    currentTab = "library"
                                }
                            )
                        }
                    }
                    "library" -> LibraryScreen(onPlaylistClick = { }, onArtistClick = {artistName -> selectedArtist = artistName
                        currentTab = "artist" })
                    "profile" -> ProfileScreen(onLogoutClick = onSignOut)
                }
            }
        }

        AnimatedVisibility(
            showFullPlayer && activeSong != null,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it })
        ) {
            activeSong?.let{ song ->
                FullPlayerScreen(
                    song = song,
                    isPlaying = isPlaying?: false,
                    onPlayPauseToggle = { playerViewModel.togglePlayPause() },
                    onSeek = { ms -> playerViewModel.seekTo(ms)},
                    position = position,
                    duration = duration,
                    onClose = { showFullPlayer = false },
                    onQueueClick = {
                        showQueueSheet = true
                    },
                    repeatMode = repeatMode,
                    onReplayClick = { playerViewModel.cycleRequestMode() },
                    onPreviousClick = { playerViewModel.skipPrevious() },
                    onNextClick = { playerViewModel.skipNext() },
                    onCommentClick = { showCommentsSheet = true }
                )
            }
        }

        if (showQueueSheet) {
            QueueScreen(nowPlaying = activeSong!!, upNext, onClick = { playerViewModel.playFromQueue(it)}, onClose = { showQueueSheet = false })
        }
    }
}
