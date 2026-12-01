package com.example.music_app.app

import androidx.activity.compose.BackHandler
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.music_app.app.navigation.MusicRoutes
import com.example.music_app.app.navigation.navigateToTab
import com.example.music_app.domain.model.song.Artist
import com.example.music_app.domain.model.playlist.Playlist
import com.example.music_app.domain.model.song.RepeatMode
import com.example.music_app.domain.model.song.Song
import com.example.music_app.presentation.artist.ArtistScreen
import com.example.music_app.presentation.artist.ArtistViewModel
import com.example.music_app.presentation.auth.AuthScreen
import com.example.music_app.presentation.auth.AuthViewModel
import com.example.music_app.presentation.auth.VerifyEmailScreen
import com.example.music_app.presentation.fullscreen.FullPlayerScreen
import com.example.music_app.presentation.fullscreen.PlayerViewModel
import com.example.music_app.presentation.home.HomeScreen
import com.example.music_app.components.AddToPlaylistSheet
import com.example.music_app.components.CreatePlaylistDialog
import com.example.music_app.presentation.library.LibraryScreen
import com.example.music_app.presentation.library.LibraryViewModel
import com.example.music_app.components.PlaylistDetailScreen
import com.example.music_app.presentation.profile.ProfileScreen
import com.example.music_app.presentation.profile.ProfileViewModel
import com.example.music_app.presentation.queue.QueueScreen
import com.example.music_app.presentation.review.CommentsSheet
import com.example.music_app.presentation.review.CommentsViewModel
import com.example.music_app.presentation.search.SearchScreen
import com.example.music_app.presentation.search.SearchViewModel
import com.example.music_app.components.MiniPlayerBar
import com.example.music_app.utils.WindowWidth
import com.example.music_app.utils.rememberWindowWidth

@Composable
fun MusicScreen(
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val authState by authViewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(authState.error) {
        authState.error?.let { message ->
            snackbarHostState.showSnackbar(message)
            authViewModel.consumeError()
        }
    }

    when {
        authState.isBootstrapping -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        authState.pendingVerificationEmail != null -> {
            Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->
                Box(modifier = Modifier.padding(padding)) {
                    VerifyEmailScreen(
                        email = authState.pendingVerificationEmail!!,
                        isLoading = authState.isLoading,
                        onContinue = authViewModel::continueAfterVerification,
                        onResend = authViewModel::resend,
                        onBack = authViewModel::cancelVerification
                    )
                }
            }
        }

        !authState.canEnterApp -> {
            Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->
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
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val currentTab = when (currentRoute) {
        MusicRoutes.ARTIST,
        MusicRoutes.PLAYLIST -> MusicRoutes.LIBRARY

        else -> currentRoute ?: MusicRoutes.HOME
    }
    var showFullPlayer by remember { mutableStateOf(false) }

    val playerViewModel: PlayerViewModel = hiltViewModel()
    val activeSong by playerViewModel.currentSong.collectAsStateWithLifecycle(initialValue = null)
    val isPlaying by playerViewModel.isPlaying.collectAsStateWithLifecycle(initialValue = null)
    val position by playerViewModel.currentProgress.collectAsStateWithLifecycle(initialValue = 0L)
    val duration by playerViewModel.duration.collectAsStateWithLifecycle(initialValue = 0L)
    val upNext by playerViewModel.upNext.collectAsStateWithLifecycle(initialValue = emptyList())
    var showQueueSheet by remember { mutableStateOf(false) }
    var showCommentsSheet by remember { mutableStateOf(false) }
    val repeatMode by playerViewModel.repeatMode.collectAsStateWithLifecycle(initialValue = RepeatMode.OFF)

    val libraryViewModel: LibraryViewModel = hiltViewModel()
    val likedIds by libraryViewModel.likedIds.collectAsStateWithLifecycle()
    val playlists by libraryViewModel.playlist.collectAsStateWithLifecycle()
    val likedSongs by libraryViewModel.likedSongs.collectAsStateWithLifecycle()
    val playlistSongs by libraryViewModel.playlists.collectAsStateWithLifecycle()

    var songForPlaylistSheet by remember { mutableStateOf<Song?>(null) }
    var selectedPlaylist by remember { mutableStateOf<Playlist?>(null) }
    var showCreateDialog by remember { mutableStateOf(false) }

    val commentsViewModel: CommentsViewModel = hiltViewModel()
    val reviews by commentsViewModel.review.collectAsStateWithLifecycle()
    val loading by commentsViewModel.loading.collectAsStateWithLifecycle()

    val artistViewModel: ArtistViewModel = hiltViewModel()
    val artists by artistViewModel.artist.collectAsStateWithLifecycle()
    val artistSongs by artistViewModel.songs.collectAsStateWithLifecycle()
    val artistLoading by artistViewModel.loading.collectAsStateWithLifecycle()

    val profileViewModel: ProfileViewModel = hiltViewModel()
    var selectedArtists by remember { mutableStateOf<Artist?>(null) }
    var libraryTab by remember { mutableIntStateOf(0) }

    val useNavRail = rememberWindowWidth() != WindowWidth.Compact
    val colors = MaterialTheme.colorScheme

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (currentTab != "queue") {
                    Column {
                        activeSong?.let { song ->
                            if (!showFullPlayer) {
                                MiniPlayerBar(
                                    title = song.title,
                                    artist = song.artist,
                                    isPlaying = isPlaying ?: false,
                                    imageUrl = song.imageUrl ?: "",
                                    onPlayPauseToggle = { playerViewModel.togglePlayPause() },
                                    onClick = { showFullPlayer = true },
                                    onClose = { playerViewModel.stop() }
                                )
                            }
                        }

                        if (!useNavRail) {
                            NavigationBar(containerColor = colors.surfaceContainer) {
                                NavigationBarItem(
                                    selected = currentTab == MusicRoutes.HOME,
                                    onClick = { navController.navigateToTab(MusicRoutes.HOME) },
                                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                                    label = { Text("Home") }
                                )
                                NavigationBarItem(
                                    selected = currentTab == MusicRoutes.SEARCH,
                                    onClick = { navController.navigateToTab(MusicRoutes.SEARCH) },
                                    icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                                    label = { Text("Search") }
                                )
                                NavigationBarItem(
                                    selected = currentTab == MusicRoutes.LIBRARY,
                                    onClick = { navController.navigateToTab(MusicRoutes.LIBRARY) },
                                    icon = { Icon(Icons.Default.LibraryMusic, contentDescription = "Library") },
                                    label = { Text("Library") }
                                )
                                NavigationBarItem(
                                    selected = currentTab == MusicRoutes.PROFILE,
                                    onClick = { navController.navigateToTab(MusicRoutes.PROFILE) },
                                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                                    label = { Text("Profile") }
                                )
                            }
                        }
                    }
                }
            },
            containerColor = colors.background
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail && currentTab != "queue") {
                    NavigationRail(
                        containerColor = colors.surfaceContainer
                    ) {
                        NavigationRailItem(
                            selected = currentTab == MusicRoutes.HOME,
                            onClick = { navController.navigateToTab(MusicRoutes.HOME) },
                            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                            label = { Text("Home") }
                        )
                        NavigationRailItem(
                            selected = currentTab == MusicRoutes.SEARCH,
                            onClick = { navController.navigateToTab(MusicRoutes.SEARCH) },
                            icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                            label = { Text("Search") }
                        )
                        NavigationRailItem(
                            selected = currentTab == MusicRoutes.LIBRARY,
                            onClick = { navController.navigateToTab(MusicRoutes.LIBRARY) },
                            icon = { Icon(Icons.Default.LibraryMusic, contentDescription = "Library") },
                            label = { Text("Library") }
                        )
                        NavigationRailItem(
                            selected = currentTab == MusicRoutes.PROFILE,
                            onClick = { navController.navigateToTab(MusicRoutes.PROFILE) },
                            icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                            label = { Text("Profile") }
                        )
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = MusicRoutes.HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(MusicRoutes.HOME) {
                        HomeScreen(
                            onSongClick = { showFullPlayer = true },
                            onSongSelected = { song ->
                                playerViewModel.playsong(song)
                                showFullPlayer = true
                            },
                            onAddSongToPlaylistClick = { song ->
                                songForPlaylistSheet = song
                            },
                            onPlaylistClick = { navController.navigate(MusicRoutes.LIBRARY) },
                            onProfileClick = { navController.navigate(MusicRoutes.PROFILE) }
                        )
                    }
                    composable(MusicRoutes.SEARCH) {
                        val viewModel: SearchViewModel = androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel()
                        SearchScreen(
                            viewModel,
                            onClick = { song ->
                                playerViewModel.playsong(song)
                                showFullPlayer = true
                            },
                            onAddSongToPlaylistClick = { song ->
                                songForPlaylistSheet = song
                            },
                        )
                    }
                    composable(MusicRoutes.ARTIST) {
                        selectedArtists?.let { a ->
                            LaunchedEffect(a.id) { artistViewModel.artistSong(id = a.id) }
                            ArtistScreen(
                                artist = a,
                                songs = artistSongs,
                                loading = artistLoading,
                                onBackClick = { navController.popBackStack() },
                                onPlayAll = { playerViewModel.playAll(artistSongs, 0); showFullPlayer = true },
                                onSongClick = { i -> playerViewModel.playAll(artistSongs, i); showFullPlayer = true }
                            )
                        }
                    }
                    composable(MusicRoutes.PLAYLIST) {
                        selectedPlaylist?.let { p ->
                            LaunchedEffect(p.id) { libraryViewModel.loadPlaylistSongs(id = p.id) }
                            PlaylistDetailScreen(
                                playlist = p,
                                songs = playlistSongs,
                                onBack = { navController.popBackStack() },
                                onPlay = { i ->
                                    playerViewModel.playAll(
                                        playlistSongs,
                                        i
                                    ); showFullPlayer = true
                                },
                                onRemove = { libraryViewModel.removeFromPlaylist(p.id, it) },
                                onDelete = {
                                    libraryViewModel.deletePlaylist(p.id); navController.popBackStack()
                                }
                            )
                        }
                    }
                    composable(MusicRoutes.LIBRARY) {
                        LibraryScreen(
                            selectedTab = libraryTab,
                            onTabSelected = { libraryTab = it },
                            playlists = playlists,
                            likedSongs = likedSongs,
                            artists = artists,
                            onCreatePlaylistClick = { showCreateDialog = true },
                            onPlaylistClick = { selectedPlaylist = it; navController.navigate(MusicRoutes.PLAYLIST) },
                            onLikedSongClick = { i ->
                                playerViewModel.playAll(
                                    likedSongs,
                                    i
                                ); showFullPlayer = true
                            },
                            onArtistClick = {
                                selectedArtists = it; navController.navigate(
                                    MusicRoutes.ARTIST
                                )
                            }
                        )
                    }
                    composable(MusicRoutes.PROFILE) { ProfileScreen(profileViewModel, onLogoutClick = onSignOut) }
                }
            }
        }
        BackHandler(enabled = showCommentsSheet || showQueueSheet || showFullPlayer) {
            when {
                showCommentsSheet -> showCommentsSheet = false
                showQueueSheet -> showQueueSheet = false
                showFullPlayer -> showFullPlayer = false
            }
        }
    }

    AnimatedVisibility(
        showFullPlayer && activeSong != null,
        enter = slideInVertically(initialOffsetY = { it }),
        exit = slideOutVertically(targetOffsetY = { it })
    ) {
        activeSong?.let { song ->
            FullPlayerScreen(
                song = song,
                isPlaying = isPlaying ?: false,
                onPlayPauseToggle = { playerViewModel.togglePlayPause() },
                onSeek = { ms -> playerViewModel.seekTo(ms) },
                position = position,
                duration = duration,
                onClose = { showFullPlayer = false },
                onQueueClick = {
                    showQueueSheet = true
                },
                onAddToPlaylistClick = { songForPlaylistSheet = song },
                onLikeToggle = { libraryViewModel.toggleLike(song.id) },
                isLiked = song.id in likedIds,
                repeatMode = repeatMode,
                onReplayClick = { playerViewModel.cycleRequestMode() },
                onPreviousClick = { playerViewModel.skipPrevious() },
                onNextClick = { playerViewModel.skipNext() },
                onCommentClick = { showCommentsSheet = true }
            )
        }
    }

    if (showQueueSheet) {
        QueueScreen(
            nowPlaying = activeSong!!,
            upNext,
            onClick = { playerViewModel.playFromQueue(it) },
            onClose = { showQueueSheet = false }
        )
    }

    songForPlaylistSheet?.let { song ->
        AddToPlaylistSheet(
            playlists = playlists,
            onPick = { libraryViewModel.addToPlaylist(it, song) },
            onCreate = { libraryViewModel.createPlaylistAndAdd(it, song) },
            onDismiss = { songForPlaylistSheet = null }
        )
    }

    if (showCommentsSheet) {
        activeSong?.let { song ->
            LaunchedEffect(song.id) { commentsViewModel.load(song.id) }
            android.util.Log.d("Reviews", "sheet shown song=${song.id} reviews=${reviews.size}")
            CommentsSheet(
                songTitle = song.title,
                reviews = reviews,
                messages = commentsViewModel.message,
                loading = loading,
                onPost = { rating, text -> commentsViewModel.post(song.id, rating, text) },
                onDelete = { commentsViewModel.remove(song.id, it) },
                onDismiss = { showCommentsSheet = false }
            )
        }
    }

    if (showCreateDialog) {
        CreatePlaylistDialog(
            onConfirm = { libraryViewModel.createPlayList(it); showCreateDialog = false },
            onDismiss = { showCreateDialog = false }
        )
    }
}
