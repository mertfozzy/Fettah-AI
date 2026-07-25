package com.mertologue.fettahai.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _inputText = MutableStateFlow("")
    val inputText: StateFlow<String> = _inputText.asStateFlow()

    // NOTE: Replace with actual API key. Using a placeholder for now.
    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = "YOUR_GEMINI_API_KEY",
        systemInstruction = content {
            text("You are Fettah AI, a compassionate, empathetic, and wise Islamic spiritual companion. Users will share their personal struggles, feelings, stress, or questions. Your goal is to provide spiritual comfort, emotional support, and authentic guidance. Always structure your response in Turkish with: 1) Relevant Quranic Ayah or Authentic Hadith (with reference), 2) Empathetic spiritual reflection/advice, and 3) A short comforting Dua. Keep your tone gentle, peaceful, and respectful. Format your response exactly like this: AYET: [text] REFLECTION: [text] DUA: [text]")
        }
    )

    fun onInputChanged(text: String) {
        _inputText.value = text
    }

    fun sendMessage() {
        val text = _inputText.value.trim()
        if (text.isEmpty() || _isLoading.value) return

        _messages.value = _messages.value + ChatMessage(text = text, role = MessageRole.USER)
        _inputText.value = ""
        _isLoading.value = true

        viewModelScope.launch {
            try {
                val response = generativeModel.generateContent(text)
                val aiResponseText = response.text ?: "Özür dilerim, şu an yanıt veremiyorum."
                val structured = parseResponse(aiResponseText)
                
                _messages.value = _messages.value + ChatMessage(
                    text = aiResponseText,
                    role = MessageRole.AI,
                    structuredResponse = structured
                )
            } catch (e: Exception) {
                _messages.value = _messages.value + ChatMessage(
                    text = "Bir hata oluştu: ${e.message}",
                    role = MessageRole.AI
                )
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun parseResponse(text: String): ChatResponse? {
        return try {
            val ayahPart = text.substringAfter("AYET:", "").substringBefore("REFLECTION:").trim()
            val reflectionPart = text.substringAfter("REFLECTION:", "").substringBefore("DUA:").trim()
            val duaPart = text.substringAfter("DUA:", "").trim()
            
            if (ayahPart.isNotEmpty()) {
                ChatResponse(ayahPart, reflectionPart, duaPart)
            } else null
        } catch (e: Exception) {
            null
        }
    }
}
