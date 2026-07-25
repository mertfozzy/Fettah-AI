package com.mertologue.fettahai.chat

import java.util.UUID

enum class MessageRole {
    USER, AI
}

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val role: MessageRole,
    val structuredResponse: ChatResponse? = null
)

data class ChatResponse(
    val ayahHadith: String,
    val reflection: String,
    val dua: String
)
