//package com.example.music_app.presentation.queue
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Close
//import androidx.compose.material.icons.filled.DragHandle
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import com.example.music_app.domain.model.Song
//import com.example.music_app.ui.components.SongItemRow
//
//@Composable
//fun QueueScreen(nowPlaying: Song?,
//                upNext: List<Song>,
//                onClick: (Song)-> Unit,
//                onClose: () -> Unit) {
//    Column(modifier = Modifier
//        .fillMaxSize()
//        .safeDrawingPadding()
//        .background(Color(0xFF121212))
//        .padding(16.dp)) {
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceBetween,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text("Play Queue", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
//            IconButton(onClick = onClose) {
//                Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
//            }
//        }
//
//        nowPlaying?.let {
//            song ->
//            Spacer(modifier = Modifier.height(16.dp))
//            Text("Now Playing", color = Color.Green, fontWeight = FontWeight.Bold, fontSize = 14.sp)
//            SongItemRow(title = song.title, artist = song.artist, album = song.movie, duration = "", imageUrl = song.imageUrl ?: "",onClick = {})
//        }
//
//        if (upNext.isEmpty()) {
//            Text("Nothing queued", color = Color.Gray, fontSize = 14.sp,
//                modifier = Modifier.padding(top = 12.dp))
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//        Text("Up Next", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
//
//        LazyColumn {
//            items(upNext, key = {it.id}) { song ->
//                Row(verticalAlignment = Alignment.CenterVertically) {
//                    Icon(Icons.Default.DragHandle, contentDescription = "Reorder", tint = Color.Gray)
//                    Box(modifier = Modifier.weight(1f)) {
//                        SongItemRow(title = song.title, artist = song.artist, album = song.movie, duration = "", imageUrl = song.imageUrl ?: "", onClick = { onClick(song) })
//                    }
//                }
//            }
//        }
//    }
//}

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
import androidx.compose.ui.unit.sp
import com.example.music_app.domain.model.Song
import com.example.music_app.ui.components.SongItemRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QueueScreen(
    nowPlaying: Song?,
    upNext: List<Song>,
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false),
    onClick: (Song) -> Unit,
    onClose: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onClose,
        sheetState = sheetState,
        containerColor = Color(0xFF1E1E1E),
        scrimColor = Color.Black.copy(alpha = 0.5f),
        dragHandle = {
            BottomSheetDefaults.DragHandle(color = Color.Gray)
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight(0.85f)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp)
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
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                IconButton(onClick = onClose) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = Color.White
                    )
                }
            }

            // Now Playing Section
            nowPlaying?.let { song ->
                Text(
                    text = "Now Playing",
                    color = Color.Green,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                SongItemRow(
                    title = song.title,
                    artist = song.artist,
                    album = song.movie,
                    duration = "",
                    imageUrl = song.imageUrl ?: "",
                    onClick = {}
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Up Next Header
            Text(
                text = "Up Next",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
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
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(upNext, key = { it.id }) { song ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.DragHandle,
                                contentDescription = "Reorder",
                                tint = Color.Gray,
                                modifier = Modifier.padding(end = 8.dp)
                            )
                            Box(modifier = Modifier.weight(1f)) {
                                SongItemRow(
                                    title = song.title,
                                    artist = song.artist,
                                    album = song.movie,
                                    duration = "",
                                    imageUrl = song.imageUrl ?: "",
                                    onClick = { onClick(song) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}