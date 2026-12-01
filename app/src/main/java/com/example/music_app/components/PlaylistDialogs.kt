package com.example.music_app.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PlaylistPlay
import androidx.compose.material.icons.filled.RemoveCircleOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.music_app.domain.model.song.Artist
import com.example.music_app.domain.model.playlist.Playlist
import com.example.music_app.domain.model.song.Song
import com.example.music_app.utils.adaptiveBodySp
import com.example.music_app.utils.adaptiveCaptionSp
import com.example.music_app.utils.adaptiveHorizontalPadding
import com.example.music_app.utils.adaptiveSubtitleSp
import com.example.music_app.utils.adaptiveThumbnailDp
import com.example.music_app.utils.adaptiveTitleSp

@Composable
fun CreatePlaylistDialog(onConfirm: (String) -> Unit, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Create Playlist") },
        text = {
            OutlinedTextField(
                value = name,
                onValueChange = { if (it.length <= 60) name = it },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Name") }
            )
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(name.trim()) }, enabled = name.isNotBlank()) { Text("Create") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun AddToPlaylistSheet(
    playlists: List<Playlist>,
    onPick: (Playlist) -> Unit,
    onCreate: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var showCreate by remember { mutableStateOf(false) }
    val hPad = adaptiveHorizontalPadding()
    val subtitleSp = adaptiveSubtitleSp()
    val bodySp = adaptiveBodySp()
    val captionSp = adaptiveCaptionSp()
    val colors = MaterialTheme.colorScheme

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = colors.surfaceContainer
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .navigationBarsPadding()
            ) {
                Text(
                    "Add to playlist",
                    color = colors.onSurface,
                    fontSize = subtitleSp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = hPad, vertical = 8.dp)
                )
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { showCreate = true }
                        .padding(horizontal = hPad, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, tint = colors.primary)
                    Spacer(Modifier.width(16.dp))
                    Text("New playlist", color = colors.primary, fontSize = bodySp, fontWeight = FontWeight.SemiBold)
                }

                LazyColumn(Modifier.padding(bottom = 24.dp)) {
                    items(playlists, key = { it.id }) { p ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .clickable { onPick(p); onDismiss() }
                                .padding(horizontal = hPad, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.PlaylistPlay, contentDescription = null, tint = colors.onSurface)
                            Spacer(Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    p.title,
                                    color = colors.onSurface,
                                    fontSize = bodySp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text("${p.songCount} songs", color = colors.onSurfaceVariant, fontSize = captionSp)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCreate) {
        CreatePlaylistDialog(
            onConfirm = { onCreate(it); showCreate = false; onDismiss },
            onDismiss = { showCreate = false }
        )
    }
}

@Composable
fun PlaylistsTab(
    playlists: List<Playlist>,
    onCreateClick: () -> Unit,
    onPlaylistClick: (Playlist) -> Unit
) {
    val thumbSize = adaptiveThumbnailDp() + 12.dp
    val bodySp = adaptiveBodySp()
    val captionSp = adaptiveCaptionSp()
    val colors = MaterialTheme.colorScheme

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        item {
            Row(
                Modifier
                    .fillMaxWidth()
                    .clickable { onCreateClick() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier
                        .size(thumbSize)
                        .clip(RoundedCornerShape(6.dp))
                        .background(colors.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, tint = colors.primary)
                }
                Spacer(Modifier.width(16.dp))
                Text("Create playlist", color = colors.onBackground, fontSize = bodySp, fontWeight = FontWeight.SemiBold)
            }
        }
        items(playlists, key = { it.id }) { p ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .clickable { onPlaylistClick(p) },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier
                        .size(thumbSize)
                        .clip(RoundedCornerShape(6.dp))
                        .background(colors.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.PlaylistPlay, contentDescription = null, tint = colors.onSurface)
                }
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        p.title,
                        color = colors.onBackground,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = bodySp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text("Playlist • ${p.songCount} songs", color = colors.onSurfaceVariant, fontSize = captionSp)
                }
            }
        }
    }
}

@Composable
fun LikedSongsTab(
    songs: List<Song>,
    onSongClick: (index: Int) -> Unit
) {
    val bodySp = adaptiveBodySp()
    val colors = MaterialTheme.colorScheme
    if (songs.isEmpty()) {
        Text("Songs you like will appear here", color = colors.onSurfaceVariant, fontSize = bodySp, modifier = Modifier.padding(top = 16.dp))
        return
    }

    LazyColumn(contentPadding = PaddingValues(bottom = 16.dp)) {
        itemsIndexed(songs, key = { _, s -> s.id }) { index, s ->
            SongItemRow(
                title = s.title,
                artist = s.artist,
                album = s.movie,
                duration = "",
                onClick = { onSongClick(index) },
                imageUrl = s.imageUrl ?: "",
                onAddToPlaylistClick = { }
            )
        }
    }
}

@Composable
fun ArtistsTab(
    artists: List<Artist>,
    onArtistClick: (Artist) -> Unit
) {
    val bodySp = adaptiveBodySp()
    val colors = MaterialTheme.colorScheme
    if (artists.isEmpty()) {
        Text("No artists yet", color = colors.onSurfaceVariant, fontSize = bodySp, modifier = Modifier.padding(top = 16.dp))
        return
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(artists, key = { it.id }) { artist ->
            ArtistRow(
                artistName = artist.name,
                countOfSong = "${artist.songCount} songs",
                imageUrl = artist.imageUrl,
                onClick = { onArtistClick(artist) }
            )
        }
    }
}

@Composable
fun PlaylistDetailScreen(
    playlist: Playlist,
    songs: List<Song>,
    onBack: () -> Unit,
    onPlay: (index: Int) -> Unit,
    onRemove: (Song) -> Unit,
    onDelete: () -> Unit
) {
    var confirmDelete by remember { mutableStateOf(false) }
    val hPad = adaptiveHorizontalPadding()
    val titleSp = adaptiveTitleSp()
    val bodySp = adaptiveBodySp()
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .widthIn(max = 1000.dp)
                .fillMaxSize()
                .padding(horizontal = hPad, vertical = 12.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = colors.onBackground)
                }
                Text(
                    playlist.title,
                    color = colors.onBackground,
                    fontSize = titleSp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { confirmDelete = true }) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete playlist", tint = colors.onSurfaceVariant)
                }
            }
            Button(
                onClick = { onPlay(0) },
                enabled = songs.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .padding(vertical = 12.dp)
            ) { Text("Play", color = colors.onPrimary, fontSize = bodySp, fontWeight = FontWeight.Bold) }

            if (songs.isEmpty()) {
                Text("No songs yet. Add some from the player's menu.", color = colors.onSurfaceVariant, fontSize = bodySp)
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                itemsIndexed(songs, key = { _, s -> s.id }) { index, s ->
                    val dismissState = rememberSwipeToDismissBoxState(
                        confirmValueChange = { value ->
                            if (value == SwipeToDismissBoxValue.EndToStart) onRemove(s)
                            false
                        }
                    )
                    val swiping = dismissState.dismissDirection == SwipeToDismissBoxValue.EndToStart
                    val bgColor by animateColorAsState(
                        targetValue = if (swiping) colors.error else Color.Transparent,
                        label = "swipeBg"
                    )

                    SwipeToDismissBox(
                        state = dismissState,
                        enableDismissFromStartToEnd = false,
                        backgroundContent = {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(bgColor)
                                    .padding(end = 24.dp),
                                contentAlignment = Alignment.CenterEnd
                            ) {
                                if (swiping) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Remove",
                                        tint = colors.onError
                                    )
                                }
                            }
                        }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(colors.background)   // opaque, hides the red until you swipe
                        ) {
                            Box(Modifier.weight(1f)) {
                                SongItemRow(
                                    title = s.title,
                                    artist = s.artist,
                                    album = s.movie,
                                    duration = "",
                                    imageUrl = s.imageUrl ?: "",
                                    onClick = { onPlay(index) },
                                    onAddToPlaylistClick = { }
                                )
                            }
                        }
                    }
                }
            }

            if (confirmDelete) {
                AlertDialog(
                    onDismissRequest = { confirmDelete = false },
                    title = { Text("Delete \"${playlist.title}\"?") },
                    text = { Text("The songs themselves stay in your catalog.") },
                    confirmButton = {
                        TextButton(onClick = { confirmDelete = false; onDelete() }) { Text("Delete", color = colors.error) }
                    },
                    dismissButton = {
                        TextButton(onClick = { confirmDelete = false }) {
                            Text("Cancel")
                        }
                    }
                )
            }
        }
    }
}
