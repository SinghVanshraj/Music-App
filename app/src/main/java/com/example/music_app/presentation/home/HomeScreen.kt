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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.example.music_app.domain.model.song.Song
import com.example.music_app.components.SongItemRow
import com.example.music_app.utils.adaptiveBodySp
import com.example.music_app.utils.adaptiveCaptionSp
import com.example.music_app.utils.adaptiveCardSizeDp
import com.example.music_app.utils.adaptiveHorizontalPadding
import com.example.music_app.utils.adaptiveSectionSpacing
import com.example.music_app.utils.adaptiveSubtitleSp
import com.example.music_app.utils.adaptiveTitleSp
import kotlinx.coroutines.delay
import java.time.LocalTime
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun HomeScreen(
    onSongClick: () -> Unit,
    onSongSelected: (Song) -> Unit,
    onPlaylistClick: () -> Unit,
    onAddSongToPlaylistClick: (Song) -> Unit = {},
    onProfileClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val songs = viewModel.songs.collectAsLazyPagingItems()
    val recent by viewModel.recentSongs.collectAsStateWithLifecycle()

    val hPad = adaptiveHorizontalPadding()
    val sectionSpacing = adaptiveSectionSpacing()
    val cardSize = adaptiveCardSizeDp()
    val titleSp = adaptiveTitleSp()
    val subtitleSp = adaptiveSubtitleSp()
    val bodySp = adaptiveBodySp()
    val captionSp = adaptiveCaptionSp()
    val context = LocalContext.current
    val cardPx = with(LocalDensity.current) { cardSize.roundToPx() }
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 1000.dp)
                .fillMaxSize()
                .padding(horizontal = hPad),
            verticalArrangement = Arrangement.spacedBy(sectionSpacing),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            item(contentType = "header") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = rememberGreeting(),
                            fontSize = titleSp,
                            fontWeight = FontWeight.Bold,
                            color = colors.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            "Discover new music",
                            fontSize = bodySp,
                            color = colors.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onProfileClick) {
                        Icon(
                            Icons.Default.AccountCircle,
                            contentDescription = "Profile",
                            tint = colors.onBackground
                        )
                    }
                }
            }

            if (recent.isNotEmpty()) {
                item(contentType = "recent") {
                    Text(
                        "Recently Played",
                        fontSize = subtitleSp,
                        fontWeight = FontWeight.Bold,
                        color = colors.onBackground
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        items(recent, key = { it.id }, contentType = { "recent_card" }) { song ->
                            val recentRequest = remember(song.imageUrl, cardPx) {
                                ImageRequest.Builder(context)
                                    .data(song.imageUrl)
                                    .size(cardPx)
                                    .build()
                            }
                            Column(
                                modifier = Modifier
                                    .width(cardSize)
                                    .clickable { onSongSelected(song) }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(cardSize)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(colors.surfaceVariant),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (song.imageUrl != null) {
                                        AsyncImage(
                                            model = recentRequest,
                                            contentDescription = song.title,
                                            modifier = Modifier.fillMaxSize(),
                                            contentScale = ContentScale.Crop
                                        )
                                    } else {
                                        Icon(
                                            Icons.Default.MusicNote,
                                            contentDescription = null,
                                            tint = colors.onSurfaceVariant,
                                            modifier = Modifier.size(cardSize * 0.4f)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    song.title,
                                    color = colors.onBackground,
                                    fontSize = bodySp,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    song.artist,
                                    color = colors.onSurfaceVariant,
                                    fontSize = captionSp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            item(contentType = "section_title") {
                Text(
                    "Popular & Trending",
                    fontSize = subtitleSp,
                    fontWeight = FontWeight.Bold,
                    color = colors.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            when (val refresh = songs.loadState.refresh) {
                is LoadState.Loading -> item(contentType = "status") { CenteredSpinner() }
                is LoadState.Error -> item(contentType = "status") {
                    RetryRow(refresh.error.message ?: "Couldn't load songs") {
                        songs.retry()
                    }
                }
                else -> Unit
            }

            items(
                count = songs.itemCount,
                key = songs.itemKey { it.id },
                contentType = { "song" }
            ) { index ->
                songs[index]?.let { song ->
                    SongItemRow(
                        title = song.title,
                        artist = song.artist,
                        album = song.movie,
                        imageUrl = song.imageUrl ?: "",
                        duration = "",
                        onClick = { onSongSelected(song) },
                        onAddToPlaylistClick = { onAddSongToPlaylistClick(song) }
                    )
                }
            }

            when (val append = songs.loadState.append) {
                is LoadState.Loading -> item(contentType = "status") { CenteredSpinner() }
                is LoadState.Error -> item(contentType = "status") {
                    Log.e("my app", append.error.message ?: "Couldn't load more")
                    RetryRow(append.error.message ?: "Couldn't load more") { songs.retry() }
                }
                else -> Unit
            }
        }
    }
}

@Composable
private fun CenteredSpinner() {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(16.dp),
        Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun RetryRow(message: String, onRetry: () -> Unit) {
    val bodySp = adaptiveBodySp()
    val colors = MaterialTheme.colorScheme
    Column(
        Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(message, color = colors.onSurfaceVariant, fontSize = bodySp)
        TextButton(onClick = onRetry) { Text("Retry", color = colors.primary) }
    }
}

fun greetingFor(time: LocalTime = LocalTime.now()): String = when (time.hour) {
    in 5..11 -> "Good morning"
    in 12..16 -> "Good afternoon"
    in 17..20 -> "Good Evening"
    else -> "Good night"
}

@Composable
fun rememberGreeting(): String {
    var greeting by remember { mutableStateOf(greetingFor()) }

    LaunchedEffect(Unit) {
        while (true) {
            greeting = greetingFor()
            delay(60_000L.milliseconds)
        }
    }
    return greeting
}
