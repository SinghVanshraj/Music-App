package com.example.music_app.presentation.artist

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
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
import com.example.music_app.ui.utils.adaptiveThumbnailDp

@Composable
fun ArtistRow(
    artistName: String,
    imageUrl: String?,
    countOfSong: String,
    onClick: () -> Unit,
    onMoreClick: () -> Unit = {}
) {
    val thumbSize = adaptiveThumbnailDp() + 8.dp
    val titleSp = adaptiveBodySp()
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Round Circular Image Placeholder
        Box(
            modifier = Modifier
                .size(thumbSize)
                .clip(CircleShape)
                .background(colors.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            if (!imageUrl.isNullOrBlank()) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = artistName,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    tint = colors.onSurfaceVariant,
                    modifier = Modifier.size(thumbSize * 0.56f)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Artist Info
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = artistName,
                color = colors.onBackground,
                fontWeight = FontWeight.SemiBold,
                fontSize = titleSp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
