package com.example.music_app.presentation.review

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.music_app.domain.model.song.Review
import com.example.music_app.utils.adaptiveBodySp
import com.example.music_app.utils.adaptiveCaptionSp
import com.example.music_app.utils.adaptiveHorizontalPadding
import com.example.music_app.utils.adaptiveSubtitleSp
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentsSheet(
    songTitle: String,
    reviews: List<Review>,
    loading: Boolean,
    messages: Flow<String>,
    onPost: (rating: Int, text: String) -> Unit,
    onDelete: (Review) -> Unit,
    onDismiss: () -> Unit,
) {
    var rating by remember { mutableIntStateOf(0) }
    var text by remember { mutableStateOf("") }
    val average = if (reviews.isEmpty()) null else reviews.map { it.rating }.average()

    val hosSnackbarHostState = remember { SnackbarHostState() }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val hPad = adaptiveHorizontalPadding()
    val subtitleSp = adaptiveSubtitleSp()
    val bodySp = adaptiveBodySp()
    val captionSp = adaptiveCaptionSp()
    val colors = MaterialTheme.colorScheme

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = colors.surfaceContainer
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .heightIn(max = 640.dp)
                    .imePadding()
                    .navigationBarsPadding()
                    .padding(horizontal = hPad)
                    .padding(bottom = 24.dp)
            ) {
                Text("Reviews", color = colors.onSurface, fontSize = subtitleSp, fontWeight = FontWeight.Bold)
                Text(
                    if (average != null) "$songTitle • ${"%.1f".format(average)} ★ (${reviews.size})" else songTitle,
                    color = colors.onSurfaceVariant,
                    fontSize = captionSp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(12.dp))
                Row {
                    (1..5).forEach { star ->
                        IconButton(onClick = { rating = star }) {
                            Icon(
                                if (star <= rating) Icons.Default.Star else Icons.Outlined.StarBorder,
                                contentDescription = "$star stars",
                                tint = if (star <= rating) colors.primary else colors.onSurfaceVariant
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = text,
                    onValueChange = { if (it.length <= 300) text = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Write a comment (optional)", color = colors.onSurfaceVariant, fontSize = bodySp) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = colors.onSurface,
                        unfocusedTextColor = colors.onSurface
                    )
                )
                Button(
                    onClick = { onPost(rating, text); text = ""; rating = 0 },
                    enabled = rating > 0,
                    colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .padding(top = 8.dp)
                ) { Text("Post", color = colors.onPrimary, fontSize = bodySp, fontWeight = FontWeight.Bold) }

                Spacer(Modifier.height(12.dp))
                when {
                    loading -> Box(
                        Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        Alignment.Center
                    ) { CircularProgressIndicator() }

                    reviews.isEmpty() -> Text("No reviews yet. Be the first.", color = colors.onSurfaceVariant, fontSize = bodySp)
                    else -> LazyColumn(Modifier.weight(1f, fill = false)) {
                        items(reviews, key = { it.id }) { r ->
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        "${if (r.isMine) "You" else r.author} • ${"★".repeat(r.rating)}",
                                        color = colors.onSurface,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = bodySp
                                    )
                                    if (r.text.isNotBlank()) Text(
                                        r.text,
                                        color = colors.onSurfaceVariant,
                                        fontSize = bodySp
                                    )
                                    Text(r.date, color = colors.onSurfaceVariant, fontSize = captionSp)
                                }
                                if (r.isMine) {
                                    IconButton(onClick = { onDelete(r) }) {
                                        Icon(
                                            Icons.Default.Delete,
                                            contentDescription = "Delete",
                                            tint = colors.onSurfaceVariant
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
}
