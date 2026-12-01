package com.example.music_app.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.music_app.utils.adaptiveAvatarDp
import com.example.music_app.utils.adaptiveBodySp
import com.example.music_app.utils.adaptiveHorizontalPadding
import com.example.music_app.utils.adaptiveTitleSp

@Composable
fun ProfileScreen(viewModel: ProfileViewModel = hiltViewModel(), onLogoutClick: () -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val hPad = adaptiveHorizontalPadding()
    val avatarSize = adaptiveAvatarDp()
    val titleSp = adaptiveTitleSp()
    val bodySp = adaptiveBodySp()
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = hPad, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .size(avatarSize)
                    .clip(CircleShape)
                    .background(colors.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                if (!state.avatarUrl.isNullOrEmpty()) {
                    AsyncImage(
                        model = state.avatarUrl,
                        contentDescription = "Profile Picture",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = colors.onSurfaceVariant,
                        modifier = Modifier.size(avatarSize * 0.6f)
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                state.username,
                color = colors.onBackground,
                fontSize = titleSp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                state.email ?: "Browsing as guest",
                color = colors.onSurfaceVariant,
                fontSize = bodySp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(32.dp))

//            Card(
//                modifier = Modifier.fillMaxWidth(),
//                colors = CardDefaults.cardColors(containerColor = colors.surfaceContainer)
//            ) {
//                Column(modifier = Modifier.padding(16.dp)) {
//                    Text(
//                        "Listening History",
//                        color = colors.onSurface,
//                        fontWeight = FontWeight.Bold,
//                        fontSize = bodySp
//                    )
//                    Spacer(modifier = Modifier.height(8.dp))
//                    Text(
//                        "• 120 songs played this week",
//                        color = colors.onSurfaceVariant,
//                        fontSize = bodySp
//                    )
//                }
//            }

            Spacer(modifier = Modifier.weight(1f, fill = true))
            Spacer(modifier = Modifier.height(24.dp))

            OutlinedButton(
                onClick = onLogoutClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = if (state.isGuest) colors.onBackground else colors.error
                )
            ) {
                Text(
                    if (state.isGuest) "Sign in / Sign up" else "Log Out",
                    fontSize = bodySp
                )
            }
        }
    }
}
