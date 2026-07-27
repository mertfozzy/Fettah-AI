package com.mertologue.fettahai.ui.chat

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mertologue.fettahai.data.model.GroqMessage
import com.mertologue.fettahai.data.model.GroqRequest
import com.mertologue.fettahai.data.repository.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {
    private val repository = ChatRepository()
    
    private val _messages = mutableStateListOf<ChatMessage>()
    val messages: List<ChatMessage> = _messages

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val systemPrompt = "Sen Fettah uygulamasının manevi rehber ve destek asistanısın. Kullanıcılara nazik, huzur veren, İslami ölçülere uygun, yapıcı ve samimi bir dille kısa ve öz cevaplar veriyorsun."

    init {
        // Initial greeting
        _messages.add(ChatMessage("Selamun Aleyküm, ben Fettah AI. Bugün size nasıl yardımcı olabilirim?", false))
    }

    fun sendMessage(text: String) {
        if (text.isBlank()) return

        _messages.add(ChatMessage(text, true))
        _isLoading.value = true

        viewModelScope.launch {
            try {
                val groqMessages = mutableListOf<GroqMessage>()
                groqMessages.add(GroqMessage(role = "system", content = systemPrompt))
                
                // Add conversation history (optional, but good for context)
                // For now, let's just send the current message to keep it simple as requested
                // but usually we'd send more context.
                _messages.forEach { msg ->
                    groqMessages.add(GroqMessage(
                        role = if (msg.isUser) "user" else "assistant",
                        content = msg.text
                    ))
                }

                val request = GroqRequest(messages = groqMessages)
                val response = repository.getChatCompletion(request)
                
                val aiResponse = response.choices.firstOrNull()?.message?.content
                    ?: "Maalesef bir cevap alamadım."
                
                _messages.add(ChatMessage(aiResponse, false))
            } catch (e: Exception) {
                _messages.add(ChatMessage("Bir hata oluştu: ${e.localizedMessage ?: "Bağlantı sorunu"}. Lütfen tekrar deneyin.", false))
            } finally {
                _isLoading.value = false
            }
        }
    }
}
