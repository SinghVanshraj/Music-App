package com.example.music_app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.music_app.ui.utils.adaptiveBodySp
import com.example.music_app.ui.utils.adaptiveCaptionSp
import com.example.music_app.ui.utils.adaptiveMiniPlayerHeightDp
import com.example.music_app.ui.utils.adaptiveThumbnailDp

@Composable
fun MiniPlayerBar(
    title: String,
    artist: String,
    isPlaying: Boolean,
    onClose: () -> Unit,
    imageUrl: String,
    onPlayPauseToggle: () -> Unit,
    onClick: () -> Unit
) {
    val minHeight = adaptiveMiniPlayerHeightDp()
    val thumbSize = (adaptiveThumbnailDp() - 4.dp).coerceAtLeast(40.dp)
    val titleSp = adaptiveBodySp()
    val artistSp = adaptiveCaptionSp()
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = minHeight)
            .background(colors.surfaceVariant)
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(thumbSize)
                .clip(RoundedCornerShape(4.dp))
                .background(colors.surfaceContainer),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = colors.onSurface,
                fontWeight = FontWeight.Medium,
                fontSize = titleSp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = artist,
                color = colors.onSurfaceVariant,
                fontSize = artistSp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        IconButton(onClick = onPlayPauseToggle) {
            Icon(
                if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = null,
                tint = colors.onSurface
            )
        }
        IconButton(onClick = onClose) {
            Icon(
                Icons.Default.Close,
                contentDescription = "Close player",
                tint = colors.onSurface
            )
        }
    }
}
