package com.example.music_app.presentation.home

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import coil3.compose.AsyncImage
import com.example.music_app.domain.model.Song
import com.example.music_app.ui.components.SongItemRow

@Composable
fun HomeScreen(
    onSongClick: () -> Unit,
    onSongSelected: (Song) -> Unit,
    onPlaylistClick: () -> Unit,
    onProfileClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val songs = viewModel.songs.collectAsLazyPagingItems()
    val recent by viewModel.recentSongs.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Good Afternoon", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Discover new music", fontSize = 14.sp, color = Color.Gray)
                }
                IconButton(onClick = onProfileClick) {
                    Icon(Icons.Default.AccountCircle, contentDescription = "Profile", tint = Color.White)
                }
            }
        }

        if(recent.isNotEmpty()) {
            item {
                Text(
                    "Recently Played",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(12.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(recent, key = { it.id }) { song ->
                        Column(modifier = Modifier
                            .width(120.dp)
                            .clickable { onSongSelected(song) }) {
                            Box(
                                modifier = Modifier
                                    .size(120.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color.DarkGray),
                                contentAlignment = Alignment.Center
                            ) {
                                if(song.imageUrl != null) {
                                    AsyncImage(
                                        model = song.imageUrl,
                                        contentDescription = song.title,
                                        modifier = Modifier.size(120.dp),
                                        contentScale = ContentScale.Crop
                                    )
                                }else {
                                    Icon(
                                        Icons.Default.MusicNote,
                                        contentDescription = null,
                                        tint = Color.LightGray,
                                        modifier = Modifier.size(48.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(song.title, color = Color.White, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(song.artist, color = Color.Gray, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
        }

        item {
            Text("Popular & Trending", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Spacer(modifier = Modifier.height(8.dp))
        }

        when(val refresh = songs.loadState.refresh) {
            is LoadState.Loading -> item { CenteredSpinner() }
            is LoadState.Error -> item {
                RetryRow(refresh.error.message ?: "Couldn't load songs") {
                    songs.retry()
                }
            }
            else -> Unit
        }

        items(
            count = songs.itemCount,
            key = songs.itemKey { it.id }
        ) { index -> songs[index]?.let {
            song -> SongItemRow(
                title = song.title,
                artist = song.artist,
                album = song.movie,
                imageUrl = song.imageUrl ?: "",
                duration = "",
                onClick = { onSongSelected(song) }
            )
        }
        }

        when (val append = songs.loadState.append) {
            is LoadState.Loading -> item { CenteredSpinner() }
            is LoadState.Error -> item {
                Log.e("my app",append.error.message ?: "Couldn't load more")
                RetryRow(append.error.message ?: "Couldn't load more") { songs.retry() }
            }
            else -> Unit
        }
    }
}

@Composable
private fun CenteredSpinner() {
    Box(Modifier
        .fillMaxWidth()
        .padding(16.dp), Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
private fun RetryRow(message: String, onRetry: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(message, color = Color.Gray, fontSize = 14.sp)
        TextButton(onClick = onRetry) { Text("Retry", color = Color.Green) }
    }
}