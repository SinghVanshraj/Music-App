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
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.music_app.domain.model.Song
import com.example.music_app.ui.components.SearchResultItemRow

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    onClick: (Song) -> Unit
) {
    val query by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResult by viewModel.searchResult.collectAsStateWithLifecycle()
    val genres = listOf("Pop", "Hip-Hop", "Rock", "Electronic", "Indie", "R&B", "Jazz", "Classical")

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        Text("Search", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = query,
            onValueChange = { text -> viewModel.search(text) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Songs, Artists, Albums, Genres...", color = Color.Gray) },
            leadingIcon = {
                Icon(
                    Icons.Default.Search,
                    contentDescription = null,
                    tint = Color.Gray
                )
            },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { viewModel.search("") }) {
                        Icon(Icons.Default.Close, contentDescription = "Clear", tint = Color.Gray)
                    }
                }
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF282828),
                unfocusedContainerColor = Color(0xFF282828),
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )

        if(query.isBlank()) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                "Browse Genres",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
        if (query.isNotBlank()) {
            LazyColumn {
                items(searchResult) { song ->
                    SearchResultItemRow(
                        title = song.title,
                        imageUrl = song.imageUrl ?: "",
                        artist = song.artist,
                        onClick = { onClick(song) }
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(genres) { genre ->
                    Box(
                        modifier = Modifier
                            .height(90.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFF282828))
                            .padding(12.dp),
                        contentAlignment = Alignment.TopStart
                    ) {
                        Text(
                            genre,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}