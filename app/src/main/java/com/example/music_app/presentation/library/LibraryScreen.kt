package com.example.music_app.presentation.library

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PlaylistPlay
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.music_app.presentation.artist.ArtistRow

@Composable
fun LibraryScreen(onPlaylistClick: () -> Unit, onArtistClick: (String) -> Unit) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val filterTabs = listOf("Playlists", "Liked Songs", "Artists", "Albums")

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Your Library", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            IconButton(onClick = { }) {
                Icon(Icons.Default.Add, contentDescription = "Create Playlist", tint = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.Transparent,
            contentColor = Color.Green,
            edgePadding = 0.dp
        ) {
            filterTabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, color = if (selectedTab == index) Color.Green else Color.Gray) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        if(selectedTab == 0)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(6) { index ->
                Row(
                    modifier = Modifier.fillMaxWidth().clickable { onPlaylistClick() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(60.dp).clip(RoundedCornerShape(6.dp)).background(Color(0xFF282828)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.PlaylistPlay, contentDescription = null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Playlist #$index", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                        Text("Playlist • 15 Songs", color = Color.Gray, fontSize = 12.sp)
                    }
                }
            }
        }
        else
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(6) { index ->
                    ArtistRow(
                        artistName = "John Doe",
                        followersOrGenre = "Something",
                        onClick = { onArtistClick("John Doe") },
                        onMoreClick = {}
                    )
            }
    }
}
}