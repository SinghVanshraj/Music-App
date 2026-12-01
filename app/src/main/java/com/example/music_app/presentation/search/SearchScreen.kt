package com.example.music_app.presentation.search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.music_app.domain.model.song.Song
import com.example.music_app.components.SearchResultItemRow
import com.example.music_app.utils.adaptiveBodySp
import com.example.music_app.utils.adaptiveHorizontalPadding
import com.example.music_app.utils.adaptiveSubtitleSp
import com.example.music_app.utils.adaptiveTitleSp

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    onClick: (Song) -> Unit,
    onAddSongToPlaylistClick: (Song) -> Unit
) {
    val query by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResult by viewModel.searchResult.collectAsStateWithLifecycle()
    val genres = listOf("Pop", "Hip-Hop", "Rock", "Electronic", "Indie", "R&B", "Jazz", "Classical")

    val hPad = adaptiveHorizontalPadding()
    val titleSp = adaptiveTitleSp()
    val subtitleSp = adaptiveSubtitleSp()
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
            Text(
                "Search",
                fontSize = titleSp,
                fontWeight = FontWeight.Bold,
                color = colors.onBackground
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = query,
                onValueChange = { text -> viewModel.search(text) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = {
                    Text(
                        "Songs, Artists, Albums, Genres...",
                        color = colors.onSurfaceVariant,
                        fontSize = bodySp
                    )
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = null,
                        tint = colors.onSurfaceVariant
                    )
                },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { viewModel.search("") }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear", tint = colors.onSurfaceVariant)
                        }
                    }
                },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = colors.surfaceVariant,
                    unfocusedContainerColor = colors.surfaceVariant,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    focusedTextColor = colors.onSurface,
                    unfocusedTextColor = colors.onSurface
                )
            )

            if (query.isBlank()) {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    "Browse Genres",
                    fontSize = subtitleSp,
                    fontWeight = FontWeight.Bold,
                    color = colors.onBackground
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (query.isNotBlank()) {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(searchResult) { song ->
                        SearchResultItemRow(
                            title = song.title,
                            imageUrl = song.imageUrl ?: "",
                            artist = song.artist,
                            onClick = { onClick(song) },
                            onAddSongToPlaylistClick = { onAddSongToPlaylistClick(song) }
                        )
                    }
                }
            } else {
                LazyVerticalGrid(
                    modifier = Modifier.weight(1f),
                    columns = GridCells.Adaptive(minSize = 150.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(genres) { genre ->
                        Box(
                            modifier = Modifier
                                .heightIn(min = 90.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(colors.surfaceVariant)
                                .padding(12.dp),
                            contentAlignment = Alignment.TopStart
                        ) {
                            Text(
                                genre,
                                color = colors.onSurface,
                                fontWeight = FontWeight.Bold,
                                fontSize = bodySp
                            )
                        }
                    }
                }
            }
        }
    }
}
