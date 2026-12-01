package com.example.music_app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlaylistAdd
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.example.music_app.ui.utils.adaptiveBodySp
import com.example.music_app.ui.utils.adaptiveCaptionSp
import com.example.music_app.ui.utils.adaptiveThumbnailDp

@Composable
fun SongItemRow(
    title: String,
    artist: String,
    album: String,
    duration: String,
    imageUrl: String,
    onClick: () -> Unit,
    onAddToPlaylistClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val thumbSize = adaptiveThumbnailDp()
    val titleSp = adaptiveBodySp()
    val captionSp = adaptiveCaptionSp()
    val colors = MaterialTheme.colorScheme

    val context = LocalContext.current
    val thumbPx = with(LocalDensity.current) { thumbSize.roundToPx() }
    val imageRequest = remember(imageUrl, thumbPx) {
        ImageRequest.Builder(context)
            .data(imageUrl)
            .size(thumbPx)
            .build()
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(thumbSize)
                .clip(RoundedCornerShape(4.dp))
                .background(colors.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = imageRequest,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = colors.onBackground,
                fontWeight = FontWeight.Medium,
                fontSize = titleSp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "$artist • $album",
                color = colors.onSurfaceVariant,
                fontSize = captionSp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        if (duration.isNotEmpty()) {
            Spacer(modifier = Modifier.width(8.dp))
            Text(duration, color = colors.onSurfaceVariant, fontSize = captionSp)
        }
        Box {
            IconButton(onClick = { expanded = true }) {
                Icon(Icons.Default.MoreVert, contentDescription = "Options", tint = colors.onBackground)
            }
            if (expanded) {
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Add to Playlist") },
                        onClick = {
                            onAddToPlaylistClick()
                            expanded = false
                        },
                        leadingIcon = {
                            Icon(Icons.Default.PlaylistAdd, contentDescription = "Add to playlist", tint = colors.onSurface)
                        }
                    )

                    DropdownMenuItem(
                        text = { Text("Download") },
                        onClick = {
                            expanded = false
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
}
