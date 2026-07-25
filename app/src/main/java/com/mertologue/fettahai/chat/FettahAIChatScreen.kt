package com.mertologue.fettahai.chat

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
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

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(MaterialTheme.colorScheme.background, Color(0xFF070B16))
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Chat Message List
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp, 16.dp, 16.dp, 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (messages.isEmpty()) {
                    item { EmptyStateHeader() }
                }

                items(messages) { message ->
                    if (message.role == MessageRole.USER) {
                        UserMessageBubble(message.text)
                    } else {
                        AiMessageBubble(message)
                    }
                }
                
                if (isLoading) {
                    item { TypingIndicator() }
                }
            }

            // Quick Start Questions (Only if chat is empty)
            if (messages.isEmpty() && !isLoading) {
                QuickStartQuestions(onQuestionClick = viewModel::quickStart)
            }

            // Input Bar
            ChatInputBar(
                text = inputText,
                onTextChange = viewModel::onInputChanged,
                onSend = viewModel::sendMessage,
                enabled = !isLoading
            )
        }
    }
}

@Composable
fun EmptyStateHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier.size(80.dp),
            color = WarmGold.copy(alpha = 0.1f),
            shape = CircleShape,
            border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.3f))
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    Icons.Filled.AutoAwesome,
                    contentDescription = null,
                    tint = WarmGold,
                    modifier = Modifier.size(40.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Selam, Ben Fettah AI",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White
        )
        Text(
            text = "Sana manevi rehberlik etmek için buradayım.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.6f)
        )
    }
}

@Composable
fun QuickStartQuestions(onQuestionClick: (String) -> Unit) {
    val questions = listOf(
        "Gelecek kaygısı yaşıyorum",
        "İş yerinde haksızlığa uğradım",
        "İçimde nedensiz bir sıkıntı var",
        "Sabırlı olmakta zorlanıyorum",
        "Dua etmek istiyorum ama ne diyeceğimi bilmiyorum"
    )

    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text(
            text = "Hızlı Başlangıç Soruları",
            style = MaterialTheme.typography.labelMedium,
            color = WarmGold,
            modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(questions) { question ->
                Surface(
                    modifier = Modifier.clickable { onQuestionClick(question) },
                    color = Color(0x1F0F172A),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
                ) {
                    Text(
                        text = question,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun TypingIndicator() {
    val infiniteTransition = rememberInfiniteTransition(label = "typing")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            color = Color(0x1F0F172A),
            shape = RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp),
            border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.2f))
        ) {
            Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                repeat(3) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .background(WarmGold.copy(alpha = alpha), CircleShape)
                    )
                }
            }
        }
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
            shape = RoundedCornerShape(20.dp, 20.dp, 4.dp, 20.dp),
            modifier = Modifier.widthIn(max = 300.dp),
            border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.2f))
        ) {
            Text(
                text = text,
                modifier = Modifier.padding(14.dp),
                color = WarmGold,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 22.sp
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
            color = Color(0x1F0F172A),
            shape = RoundedCornerShape(20.dp, 20.dp, 20.dp, 4.dp),
            border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.4f)),
            modifier = Modifier.widthIn(max = 340.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                if (message.structuredResponse != null) {
                    StructuredAiContent(message.structuredResponse)
                } else {
                    Text(
                        text = message.text,
                        color = Color.White,
                        style = MaterialTheme.typography.bodyLarge,
                        lineHeight = 24.sp
                    )
                }
            }
        }
    }
}

@Composable
fun StructuredAiContent(response: ChatResponse) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Section 1: Ayet / Hadis
        Surface(
            color = Color.White.copy(alpha = 0.05f),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = WarmGold, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Ayet / Hadis",
                        style = MaterialTheme.typography.labelSmall,
                        color = WarmGold,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = response.ayahHadith,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp),
                    color = Color.White,
                    fontStyle = FontStyle.Italic,
                    lineHeight = 22.sp
                )
            }
        }

        // Section 2: Reflection
        Column {
            Text(
                text = "Manevi Tavsiye",
                style = MaterialTheme.typography.labelSmall,
                color = WarmGold,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Text(
                text = response.reflection,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.9f),
                lineHeight = 24.sp
            )
        }

        // Section 3: Dua
        Surface(
            color = WarmGold.copy(alpha = 0.1f),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "Günün Duası",
                    style = MaterialTheme.typography.labelSmall,
                    color = WarmGold,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = response.dua,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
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
        tonalElevation = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .navigationBarsPadding()
                .imePadding(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = onTextChange,
                modifier = Modifier.weight(1f),
                placeholder = { Text("Derdini veya hissini paylaş...", color = Color.White.copy(alpha = 0.4f)) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = WarmGold,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.1f),
                    cursorColor = WarmGold,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                shape = RoundedCornerShape(28.dp),
                maxLines = 4,
                enabled = enabled
            )
            
            val isInputValid = text.isNotBlank()
            
            FloatingActionButton(
                onClick = { if (isInputValid) onSend() },
                containerColor = if (isInputValid && enabled) WarmGold else Color.White.copy(alpha = 0.1f),
                contentColor = DeepEmerald,
                shape = CircleShape,
                modifier = Modifier.size(52.dp),
                elevation = FloatingActionButtonDefaults.elevation(0.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send")
            }
        }
    }
}
