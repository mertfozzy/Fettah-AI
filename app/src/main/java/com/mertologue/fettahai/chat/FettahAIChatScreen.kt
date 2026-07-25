package com.mertologue.fettahai.chat

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mertologue.fettahai.ui.theme.DeepEmerald
import com.mertologue.fettahai.ui.theme.WarmGold

@Composable
fun FettahAIChatScreen(
    viewModel: ChatViewModel = viewModel()
) {
    val messages by viewModel.messages.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val inputText by viewModel.inputText.collectAsState()
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { message ->
                if (message.role == MessageRole.USER) {
                    UserMessageBubble(message.text)
                } else {
                    AiMessageBubble(message)
                }
            }
            if (isLoading) {
                item {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(24.dp)
                            .align(Alignment.CenterHorizontally),
                        color = WarmGold,
                        strokeWidth = 2.dp
                    )
                }
            }
        }

        ChatInputBar(
            text = inputText,
            onTextChange = viewModel::onInputChanged,
            onSend = viewModel::sendMessage,
            enabled = !isLoading
        )
    }
}

@Composable
fun UserMessageBubble(text: String) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.CenterEnd
    ) {
        Surface(
            color = DeepEmerald,
            shape = RoundedCornerShape(16.dp, 16.dp, 4.dp, 16.dp),
            modifier = Modifier.widthIn(max = 300.dp)
        ) {
            Text(
                text = text,
                modifier = Modifier.padding(12.dp),
                color = WarmGold,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun AiMessageBubble(message: ChatMessage) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.CenterStart
    ) {
        Surface(
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f),
            shape = RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp),
            border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.3f)),
            modifier = Modifier
                .widthIn(max = 320.dp)
                .clip(RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                if (message.structuredResponse != null) {
                    StructuredAiContent(message.structuredResponse)
                } else {
                    Text(
                        text = message.text,
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    }
}

@Composable
fun StructuredAiContent(response: ChatResponse) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Ayet / Hadis Section
        Surface(
            color = Color.White.copy(alpha = 0.05f),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                Text(
                    text = "Ayet / Hadis",
                    style = MaterialTheme.typography.labelMedium,
                    color = WarmGold,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = response.ayahHadith,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }
        }

        // Reflection Section
        Text(
            text = "Manevi Tavsiye",
            style = MaterialTheme.typography.labelMedium,
            color = WarmGold,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = response.reflection,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )

        // Dua Section
        Surface(
            color = DeepEmerald.copy(alpha = 0.1f),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                Text(
                    text = "Tavsiye Olunan Dua",
                    style = MaterialTheme.typography.labelMedium,
                    color = WarmGold,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = response.dua,
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmGold,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatInputBar(
    text: String,
    onTextChange: (String) -> Unit,
    onSend: () -> Unit,
    enabled: Boolean
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 4.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .navigationBarsPadding()
                .imePadding(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = onTextChange,
                modifier = Modifier.weight(1f),
                placeholder = { Text("Derdini, hissini veya sorunu yaz...") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = WarmGold,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                    cursorColor = WarmGold
                ),
                shape = RoundedCornerShape(24.dp),
                maxLines = 4,
                enabled = enabled
            )
            FloatingActionButton(
                onClick = onSend,
                containerColor = WarmGold,
                contentColor = DeepEmerald,
                shape = RoundedCornerShape(50),
                modifier = Modifier.size(48.dp),
                elevation = FloatingActionButtonDefaults.elevation(0.dp)
            ) {
                Icon(Icons.Default.Send, contentDescription = "Send")
            }
        }
    }
}
