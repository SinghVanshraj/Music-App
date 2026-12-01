package com.example.music_app.presentation.fullscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Comment
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.music_app.domain.model.song.RepeatMode
import com.example.music_app.domain.model.song.Song
import com.example.music_app.utils.adaptiveBodySp
import com.example.music_app.utils.adaptiveCaptionSp
import com.example.music_app.utils.adaptiveHorizontalPadding
import com.example.music_app.utils.adaptiveTitleSp

@Composable
fun FullPlayerScreen(
    song: Song,
    isPlaying: Boolean,
    position: Long,
    duration: Long,
    isLiked: Boolean,
    onPlayPauseToggle: () -> Unit,
    onAddToPlaylistClick: () -> Unit,
    onSeek: (Long) -> Unit,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    repeatMode: RepeatMode = RepeatMode.OFF,
    onClose: () -> Unit,
    onQueueClick: () -> Unit,
    onLikeToggle: () -> Unit = {},
    onCommentClick: () -> Unit = {},
    onReplayClick: () -> Unit = {}
) {
    var isDragging by remember { mutableStateOf(false) }
    var dragPositionMs by remember { mutableFloatStateOf(0f) }
    var expanded by remember { mutableStateOf(false) }

    val shownPositionMs = if (isDragging) dragPositionMs.toLong() else position
    val progressFraction = if (duration > 0) shownPositionMs.toFloat() / duration else 0f

    val hPad = adaptiveHorizontalPadding()
    val titleSp = adaptiveTitleSp()
    val bodySp = adaptiveBodySp()
    val captionSp = adaptiveCaptionSp()
    val colors = MaterialTheme.colorScheme
    val topGradientColor = if (isSystemInDarkTheme()) Color(0xFF381212) else Color(0xFFF3DADA)

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(topGradientColor, colors.background)))
            .safeDrawingPadding()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = { }
            )
    ) {
        val isWideLandscape = maxWidth > maxHeight && maxWidth >= 560.dp

        if (isWideLandscape) {
            val albumArtSize = minOf(maxHeight * 0.65f, maxWidth * 0.36f).coerceIn(160.dp, 360.dp)
            val playButtonSize = (maxHeight * 0.14f).coerceIn(52.dp, 76.dp)
            val skipIconSize = (maxHeight * 0.08f).coerceIn(28.dp, 42.dp)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = hPad, vertical = 12.dp)
            ) {
                PlayerTopBar(
                    expanded = expanded,
                    onExpandedChange = { expanded = it },
                    onClose = onClose,
                    onAddToPlaylistClick = onAddToPlaylistClick
                )

                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(32.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                        AlbumArtBox(song = song, size = albumArtSize)
                    }

                    Column(
                        modifier = Modifier
                            .weight(1.2f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        PlayerSongInfoAndSlider(
                            song = song,
                            titleSp = titleSp,
                            bodySp = bodySp,
                            captionSp = captionSp,
                            progressFraction = progressFraction,
                            shownPositionMs = shownPositionMs,
                            duration = duration,
                            onValueChange = { fraction ->
                                isDragging = true
                                dragPositionMs = duration * fraction
                            },
                            onValueChangeFinished = {
                                onSeek(dragPositionMs.toLong())
                                isDragging = false
                            }
                        )

                        PlayerPlaybackControls(
                            isPlaying = isPlaying,
                            repeatMode = repeatMode,
                            playButtonSize = playButtonSize,
                            skipIconSize = skipIconSize,
                            onPreviousClick = onPreviousClick,
                            onPlayPauseToggle = onPlayPauseToggle,
                            onNextClick = onNextClick,
                            onReplayClick = onReplayClick
                        )

                        PlayerUtilityBar(
                            isLiked = isLiked,
                            onLikeToggle = onLikeToggle,
                            onCommentClick = onCommentClick,
                            onReplayClick = onReplayClick,
                            onQueueClick = onQueueClick
                        )
                    }
                }
            }
        } else {
            val albumArtSize = minOf(maxWidth * 0.72f, maxHeight * 0.40f).coerceIn(160.dp, 360.dp)
            val playButtonSize = (maxWidth * 0.17f).coerceIn(56.dp, 80.dp)
            val skipIconSize = (maxWidth * 0.09f).coerceIn(28.dp, 44.dp)

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = hPad, vertical = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    PlayerTopBar(
                        expanded = expanded,
                        onExpandedChange = { expanded = it },
                        onClose = onClose,
                        onAddToPlaylistClick = onAddToPlaylistClick
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    AlbumArtBox(song = song, size = albumArtSize)
                    Spacer(modifier = Modifier.height(16.dp))

                    PlayerSongInfoAndSlider(
                        song = song,
                        titleSp = titleSp,
                        bodySp = bodySp,
                        captionSp = captionSp,
                        progressFraction = progressFraction,
                        shownPositionMs = shownPositionMs,
                        duration = duration,
                        onValueChange = { fraction ->
                            isDragging = true
                            dragPositionMs = duration * fraction
                        },
                        onValueChangeFinished = {
                            onSeek(dragPositionMs.toLong())
                            isDragging = false
                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    PlayerPlaybackControls(
                        isPlaying = isPlaying,
                        repeatMode = repeatMode,
                        playButtonSize = playButtonSize,
                        skipIconSize = skipIconSize,
                        onPreviousClick = onPreviousClick,
                        onPlayPauseToggle = onPlayPauseToggle,
                        onNextClick = onNextClick,
                        onReplayClick = onReplayClick
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    PlayerUtilityBar(
                        isLiked = isLiked,
                        onLikeToggle = onLikeToggle,
                        onCommentClick = onCommentClick,
                        onReplayClick = onReplayClick,
                        onQueueClick = onQueueClick
                    )
                }
            }
        }
    }
}

@Composable
private fun PlayerTopBar(
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onClose: () -> Unit,
    onAddToPlaylistClick: () -> Unit
) {
    val captionSp = adaptiveCaptionSp()
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onClose) {
            Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Close", tint = colors.onBackground)
        }
        Text("Now Playing", color = colors.onBackground, fontSize = captionSp, fontWeight = FontWeight.Medium)
        Box {
            IconButton(onClick = { onExpandedChange(true) }) {
                Icon(Icons.Default.MoreVert, contentDescription = "Options", tint = colors.onBackground)
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { onExpandedChange(false) }
            ) {
                DropdownMenuItem(
                    text = { Text("Add to Playlist") },
                    onClick = {
                        onExpandedChange(false)
                        onAddToPlaylistClick()
                    },
                    leadingIcon = {
                        Icon(Icons.Default.PlaylistAdd, contentDescription = "Add to playlist", tint = colors.onSurface)
                    }
                )

                DropdownMenuItem(
                    text = { Text("Download") },
                    onClick = {
                        onExpandedChange(false)
                        // Handle download
                    },
                    leadingIcon = {
                        Icon(Icons.Default.Download, contentDescription = null)
                    }
                )
            }
        }
    }
}

@Composable
private fun AlbumArtBox(song: Song, size: Dp) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(16.dp))
            .background(colors.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = song.imageUrl,
            contentDescription = "${song.title} album art",
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
private fun PlayerSongInfoAndSlider(
    song: Song,
    titleSp: androidx.compose.ui.unit.TextUnit,
    bodySp: androidx.compose.ui.unit.TextUnit,
    captionSp: androidx.compose.ui.unit.TextUnit,
    progressFraction: Float,
    shownPositionMs: Long,
    duration: Long,
    onValueChange: (Float) -> Unit,
    onValueChangeFinished: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = song.title,
            color = colors.onBackground,
            fontSize = titleSp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = song.artist,
            color = colors.onSurfaceVariant,
            fontSize = bodySp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(12.dp))

        Slider(
            value = progressFraction.coerceIn(0f, 1f),
            onValueChange = onValueChange,
            onValueChangeFinished = onValueChangeFinished,
            colors = SliderDefaults.colors(
                thumbColor = colors.onBackground,
                activeTrackColor = colors.onBackground,
                inactiveTrackColor = colors.onSurfaceVariant.copy(alpha = 0.3f)
            )
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(formatDuration(shownPositionMs), color = colors.onSurfaceVariant, fontSize = captionSp)
            Text(formatDuration(duration), color = colors.onSurfaceVariant, fontSize = captionSp)
        }
    }
}

@Composable
private fun PlayerPlaybackControls(
    isPlaying: Boolean,
    repeatMode: RepeatMode,
    playButtonSize: Dp,
    skipIconSize: Dp,
    onPreviousClick: () -> Unit,
    onPlayPauseToggle: () -> Unit,
    onNextClick: () -> Unit,
    onReplayClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = {}) {
            Icon(Icons.Default.Shuffle, contentDescription = "Shuffle", tint = colors.onSurfaceVariant)
        }
        IconButton(onClick = onPreviousClick) {
            Icon(
                Icons.Default.SkipPrevious,
                contentDescription = "Previous",
                tint = colors.onBackground,
                modifier = Modifier.size(skipIconSize)
            )
        }
        IconButton(
            onClick = onPlayPauseToggle,
            modifier = Modifier
                .size(playButtonSize)
                .background(colors.onBackground, CircleShape)
        ) {
            Icon(
                imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = if (isPlaying) "Pause" else "Play",
                tint = colors.background,
                modifier = Modifier.size(skipIconSize)
            )
        }
        IconButton(onClick = onNextClick) {
            Icon(
                Icons.Default.SkipNext,
                contentDescription = "Next",
                tint = colors.onBackground,
                modifier = Modifier.size(skipIconSize)
            )
        }
        IconButton(onClick = onReplayClick) {
            Icon(
                if (repeatMode == RepeatMode.ONE) Icons.Default.RepeatOne else Icons.Default.Repeat,
                contentDescription = "Repeat",
                tint = if (repeatMode == RepeatMode.OFF) colors.onSurfaceVariant else colors.primary
            )
        }
    }
}

@Composable
private fun PlayerUtilityBar(
    isLiked: Boolean,
    onLikeToggle: () -> Unit,
    onCommentClick: () -> Unit,
    onReplayClick: () -> Unit,
    onQueueClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onLikeToggle) {
            Icon(
                imageVector = if (isLiked) Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
                contentDescription = "Like Song",
                tint = if (isLiked) colors.primary else colors.onBackground
            )
        }
        IconButton(onClick = onCommentClick) {
            Icon(Icons.Outlined.Comment, contentDescription = "Comments", tint = colors.onBackground)
        }
        IconButton(onClick = onReplayClick) {
            Icon(Icons.Default.Replay, contentDescription = "Play Again", tint = colors.onBackground)
        }
        IconButton(onClick = onQueueClick) {
            Icon(Icons.Default.QueueMusic, contentDescription = "Queue", tint = colors.onBackground)
        }
    }
}

private fun formatDuration(ms: Long): String {
    val total = (ms / 1000).coerceAtLeast(0L)
    return "%d:%02d".format(total / 60, total % 60)
}
