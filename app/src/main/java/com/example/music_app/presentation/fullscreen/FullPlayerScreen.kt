package com.example.music_app.presentation.fullscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.music_app.domain.model.RepeatMode
import com.example.music_app.domain.model.Song

@Composable
fun FullPlayerScreen(
    song: Song,
    isPlaying: Boolean,
    position: Long,
    duration: Long,
    isLiked: Boolean = false,
    onPlayPauseToggle: () -> Unit,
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

    val shownPositionMs = if (isDragging) dragPositionMs.toLong() else position
    val progressFraction = if (duration > 0) shownPositionMs.toFloat() / duration else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = { }
            )
            .background(Brush.verticalGradient(listOf(Color(0xFF381212), Color(0xFF121212))))
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // 1. Top Header Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onClose) {
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Close", tint = Color.White)
            }
            Text("Now Playing", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            IconButton(onClick = { }) {
                Icon(Icons.Default.MoreVert, contentDescription = "Options", tint = Color.White)
            }
        }

        // 2. Centered Album Art
        Box(
            modifier = Modifier
                .size(280.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.DarkGray),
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

        // 3. Song Info & Scrub Bar
        Column(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = song.title,
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = song.artist,
                    color = Color.Gray,
                    fontSize = 16.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Seek Slider
            Slider(
                value = progressFraction.coerceIn(0f, 1f),
                onValueChange = { fraction ->
                    isDragging = true
                    dragPositionMs = duration * fraction
                },
                onValueChangeFinished = {
                    onSeek(dragPositionMs.toLong())
                    isDragging = false
                },
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = Color.White,
                    inactiveTrackColor = Color.Gray.copy(alpha = 0.3f)
                )
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(formatDuration(shownPositionMs), color = Color.Gray, fontSize = 12.sp)
                Text(formatDuration(duration), color = Color.Gray, fontSize = 12.sp)
            }
        }

        // 4. Primary Playback Controls Row (Symmetrical 5-Item Setup)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Shuffle, contentDescription = "Shuffle", tint = Color.Gray)
            }
            IconButton(onClick = onPreviousClick) {
                Icon(Icons.Default.SkipPrevious, contentDescription = "Previous", tint = Color.White, modifier = Modifier.size(36.dp))
            }
            IconButton(
                onClick = onPlayPauseToggle,
                modifier = Modifier
                    .size(64.dp)
                    .background(Color.White, CircleShape)
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                    contentDescription = if (isPlaying) "Pause" else "Play",
                    tint = Color.Black,
                    modifier = Modifier.size(36.dp)
                )
            }
            IconButton(onClick = onNextClick) {
                Icon(Icons.Default.SkipNext, contentDescription = "Next", tint = Color.White, modifier = Modifier.size(36.dp))
            }
            IconButton(onClick = onReplayClick) {
                Icon(if (repeatMode == RepeatMode.ONE) Icons.Default.RepeatOne else Icons.Default.Repeat, contentDescription = "Repeat", tint = if (repeatMode == RepeatMode.OFF) Color.Gray else Color.Green)
            }
        }

        // 5. Utility Action Bar Row (Evenly Balanced Actions)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onLikeToggle) {
                Icon(
                    imageVector = if (isLiked) Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Like Song",
                    tint = if (isLiked) Color.Green else Color.White
                )
            }
            IconButton(onClick = onCommentClick) {
                Icon(Icons.Outlined.Comment, contentDescription = "Comments", tint = Color.White)
            }
            IconButton(onClick = onReplayClick) {
                Icon(Icons.Default.Replay, contentDescription = "Play Again", tint = Color.White)
            }
            IconButton(onClick = onQueueClick) {
                Icon(Icons.Default.QueueMusic, contentDescription = "Queue", tint = Color.White)
            }
        }
    }
}

private fun formatDuration(ms: Long): String {
    val total = (ms / 1000).coerceAtLeast(0L)
    return "%d:%02d".format(total / 60, total % 60)
}