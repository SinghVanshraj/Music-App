package com.example.music_app.presentation.artist

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.music_app.domain.model.song.Artist
import com.example.music_app.domain.model.song.Song
import com.example.music_app.utils.adaptiveBodySp
import com.example.music_app.utils.adaptiveCaptionSp
import com.example.music_app.utils.adaptiveHorizontalPadding
import com.example.music_app.utils.adaptiveSubtitleSp
import com.example.music_app.utils.adaptiveThumbnailDp
import com.example.music_app.utils.adaptiveTitleSp

@Composable
fun ArtistScreen(
    artist: Artist,
    songs: List<Song>,
    loading: Boolean,
    onBackClick: () -> Unit,
    onPlayAll: () -> Unit,
    onSongClick: (index: Int) -> Unit
) {
    val hPad = adaptiveHorizontalPadding()
    val titleSp = adaptiveTitleSp()
    val subtitleSp = adaptiveSubtitleSp()
    val bodySp = adaptiveBodySp()
    val captionSp = adaptiveCaptionSp()
    val thumbSize = adaptiveThumbnailDp()
    val colors = MaterialTheme.colorScheme
    val headerTopColor = if (isSystemInDarkTheme()) Color(0xFF531111) else Color(0xFFF3DADA)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            Modifier
                .widthIn(max = 1000.dp)
                .fillMaxSize()
        ) {
            item {
                BoxWithConstraints(Modifier.fillMaxWidth()) {
                    val headerHeight = (maxWidth * 0.65f).coerceIn(220.dp, 340.dp)
                    val avatarSize = (maxWidth * 0.30f).coerceIn(100.dp, 180.dp)
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(headerHeight)
                            .background(Brush.verticalGradient(listOf(headerTopColor, colors.background)))
                    ) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Box(
                                Modifier
                                    .size(avatarSize)
                                    .clip(CircleShape)
                                    .background(colors.surfaceVariant),
                                contentAlignment = Alignment.Center
                            ) {
                                if (!artist.imageUrl.isNullOrBlank()) {
                                    AsyncImage(
                                        model = artist.imageUrl,
                                        contentDescription = artist.name,
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                } else {
                                    Icon(
                                        Icons.Default.Person,
                                        null,
                                        tint = colors.onSurfaceVariant,
                                        modifier = Modifier.size(avatarSize * 0.55f)
                                    )
                                }
                            }
                        }
                        IconButton(
                            onClick = onBackClick,
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(8.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = colors.onBackground)
                        }
                        Column(
                            Modifier
                                .align(Alignment.BottomStart)
                                .padding(horizontal = hPad, vertical = 16.dp)
                        ) {
                            Text(
                                artist.name,
                                fontSize = titleSp,
                                fontWeight = FontWeight.Bold,
                                color = colors.onBackground,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                "${songs.size.takeIf { it > 0 } ?: artist.songCount} songs",
                                fontSize = captionSp,
                                color = colors.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = hPad, vertical = 12.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    IconButton(
                        onClick = onPlayAll,
                        enabled = songs.isNotEmpty(),
                        modifier = Modifier
                            .size(52.dp)
                            .background(colors.primary, CircleShape)
                    ) {
                        Icon(Icons.Default.PlayArrow, "Play all", tint = colors.onPrimary, modifier = Modifier.size(32.dp))
                    }
                }
            }

            item {
                Text(
                    "Songs",
                    fontSize = subtitleSp,
                    fontWeight = FontWeight.Bold,
                    color = colors.onBackground,
                    modifier = Modifier.padding(horizontal = hPad, vertical = 8.dp)
                )
                if (loading) Box(Modifier.fillMaxWidth().padding(16.dp), Alignment.Center) { CircularProgressIndicator() }
                else if (songs.isEmpty()) Text(
                    "No songs yet",
                    color = colors.onSurfaceVariant,
                    fontSize = bodySp,
                    modifier = Modifier.padding(horizontal = hPad)
                )
            }

            itemsIndexed(songs, key = { _, s -> s.id }) { index, s ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { onSongClick(index) }
                        .padding(horizontal = hPad, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${index + 1}",
                        color = colors.onSurfaceVariant,
                        fontSize = bodySp,
                        modifier = Modifier.width(28.dp)
                    )
                    Box(
                        Modifier
                            .size(thumbSize)
                            .clip(RoundedCornerShape(4.dp))
                            .background(colors.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        if (s.imageUrl != null) {
                            AsyncImage(
                                model = s.imageUrl,
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else Icon(Icons.Default.MusicNote, null, tint = colors.onSurfaceVariant)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(
                            s.title,
                            color = colors.onBackground,
                            fontSize = bodySp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            s.movie,
                            color = colors.onSurfaceVariant,
                            fontSize = captionSp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            if (!artist.about.isNullOrBlank()) {
                item {
                    Spacer(Modifier.height(24.dp))
                    Text(
                        "About",
                        fontSize = subtitleSp,
                        fontWeight = FontWeight.Bold,
                        color = colors.onBackground,
                        modifier = Modifier.padding(horizontal = hPad, vertical = 8.dp)
                    )
                    Card(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = hPad, vertical = 8.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = colors.surfaceContainer)
                    ) {
                        Text(
                            artist.about,
                            color = colors.onSurfaceVariant,
                            fontSize = bodySp,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                    Spacer(Modifier.height(32.dp))
                }
            }
        }
    }
}
