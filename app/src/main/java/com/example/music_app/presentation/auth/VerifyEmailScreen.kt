package com.example.music_app.presentation.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.music_app.utils.adaptiveBodySp
import com.example.music_app.utils.adaptiveHorizontalPadding
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun VerifyEmailScreen(
    email: String,
    isLoading: Boolean,
    onContinue: () -> Unit,
    onResend: () -> Unit,
    onBack: () -> Unit
) {
    var cooldown by remember { mutableStateOf(35) }
    LaunchedEffect(cooldown) {
        if (cooldown > 0) {
            delay(1000L.milliseconds)
            cooldown--
        }
    }

    val hPad = adaptiveHorizontalPadding()
    val bodySp = adaptiveBodySp()
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = hPad, vertical = 32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Verify your email",
                style = MaterialTheme.typography.headlineSmall,
                color = colors.onBackground
            )
            Spacer(Modifier.height(12.dp))
            Text(
                "We sent a link to $email. Open it in your browser, then come back here.",
                fontSize = bodySp,
                color = colors.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(28.dp))

            Button(
                onClick = onContinue,
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp)
            ) {
                if (isLoading)
                    CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
                else
                    Text("I've verified my email", fontSize = bodySp)
            }

            TextButton(
                onClick = { onResend(); cooldown = 60 },
                enabled = cooldown == 0
            ) {
                Text(
                    if (cooldown == 0) "Resend email" else "Resend in ${cooldown}s",
                    fontSize = bodySp
                )
            }

            TextButton(onClick = onBack) {
                Text("Back", fontSize = bodySp)
            }
        }
    }
}
