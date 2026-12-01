package com.example.music_app.presentation.queue

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DragHandle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.music_app.domain.model.song.Song
import com.example.music_app.components.SongItemRow
import com.example.music_app.utils.adaptiveBodySp
import com.example.music_app.utils.adaptiveHorizontalPadding
import com.example.music_app.utils.adaptiveSubtitleSp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QueueScreen(
    nowPlaying: Song?,
    upNext: List<Song>,
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false),
    onClick: (Song) -> Unit,
    onClose: () -> Unit
) {
    val hPad = adaptiveHorizontalPadding()
    val subtitleSp = adaptiveSubtitleSp()
    val bodySp = adaptiveBodySp()
    val colors = MaterialTheme.colorScheme

    ModalBottomSheet(
        onDismissRequest = onClose,
        sheetState = sheetState,
        containerColor = colors.surfaceContainer,
        scrimColor = Color.Black.copy(alpha = 0.5f),
        dragHandle = {
            BottomSheetDefaults.DragHandle(color = colors.onSurfaceVariant)
        }
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxHeight(0.85f)
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = hPad)
            ) {
                // Header Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Play Queue",
                        fontSize = subtitleSp,
                        fontWeight = FontWeight.Bold,
                        color = colors.onSurface
                    )
                    IconButton(onClick = onClose) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = colors.onSurface
                        )
                    }
                }

                // Now Playing Section
                nowPlaying?.let { song ->
                    Text(
                        text = "Now Playing",
                        color = colors.primary,
                        fontWeight = FontWeight.Bold,
                        fontSize = bodySp
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    SongItemRow(
                        title = song.title,
                        artist = song.artist,
                        album = song.movie,
                        duration = "",
                        imageUrl = song.imageUrl ?: "",
                        onClick = {},
                        onAddToPlaylistClick = {}
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Up Next Header
                Text(
                    text = "Up Next",
                    color = colors.onSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = bodySp
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Up Next List
                if (upNext.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Nothing queued",
                            color = colors.onSurfaceVariant,
                            fontSize = bodySp
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(upNext, key = { it.id }) { song ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.Default.DragHandle,
                                    contentDescription = "Reorder",
                                    tint = colors.onSurfaceVariant,
                                    modifier = Modifier.padding(end = 8.dp)
                                )
                                Box(modifier = Modifier.weight(1f)) {
                                    SongItemRow(
                                        title = song.title,
                                        artist = song.artist,
                                        album = song.movie,
                                        duration = "",
                                        imageUrl = song.imageUrl ?: "",
                                        onClick = { onClick(song) },
                                        onAddToPlaylistClick = { }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
