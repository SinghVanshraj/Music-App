package com.example.music_app.presentation.library

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.music_app.components.ArtistsTab
import com.example.music_app.components.LikedSongsTab
import com.example.music_app.components.PlaylistsTab
import com.example.music_app.domain.model.song.Artist
import com.example.music_app.domain.model.playlist.Playlist
import com.example.music_app.domain.model.song.Song
import com.example.music_app.utils.adaptiveBodySp
import com.example.music_app.utils.adaptiveHorizontalPadding
import com.example.music_app.utils.adaptiveTitleSp

@Composable
fun LibraryScreen(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    playlists: List<Playlist>,
    likedSongs: List<Song>,
    artists: List<Artist>,
    onCreatePlaylistClick: () -> Unit,
    onPlaylistClick: (Playlist) -> Unit,
    onLikedSongClick: (index: Int) -> Unit,
    onArtistClick: (Artist) -> Unit
) {
    val filterTabs = listOf("Playlists", "Liked Songs", "Artists")
    val hPad = adaptiveHorizontalPadding()
    val titleSp = adaptiveTitleSp()
    val bodySp = adaptiveBodySp()
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 1000.dp)
                .fillMaxSize()
                .padding(horizontal = hPad, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Your Library",
                    fontSize = titleSp,
                    fontWeight = FontWeight.Bold,
                    color = colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onCreatePlaylistClick) {
                    Icon(Icons.Default.Add, contentDescription = "Create Playlist", tint = colors.onBackground)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.Transparent,
                contentColor = colors.primary
            ) {
                filterTabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { onTabSelected(index) },
                        text = {
                            Text(
                                title,
                                fontSize = bodySp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                color = if (selectedTab == index) colors.primary else colors.onSurfaceVariant
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                when (selectedTab) {
                    0 -> PlaylistsTab(
                        playlists = playlists,
                        onCreateClick = onCreatePlaylistClick,
                        onPlaylistClick = onPlaylistClick
                    )
                    1 -> LikedSongsTab(songs = likedSongs, onSongClick = onLikedSongClick)
                    2 -> ArtistsTab(artists = artists, onArtistClick = onArtistClick)
                }
            }
        }
    }
}
