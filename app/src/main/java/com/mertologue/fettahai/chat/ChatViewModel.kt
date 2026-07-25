package com.mertologue.fettahai.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import com.mertologue.fettahai.BuildConfig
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

    private val generativeModel = GenerativeModel(
        modelName = "gemini-2.0-flash",
        apiKey = BuildConfig.GEMINI_API_KEY,
        systemInstruction = content {
            text("Sen Fettah AI\u0027sın. İnsanların manevi sıkıntılarına, günlük dertlerine, stres ve kaygılarına empatiyle yaklaşan, iç ferahlatan ve yol gösteren bilge bir İslami asistansın. " +
                 "Sana gelen mesajlara her zaman şu 3 adımlı yapıda ve nazik, huzur veren bir Türkçe ile cevap ver: " +
                 "1) AYET: Ayet veya Hadis-i Şerif (Arapça, Türkçe Meali ve Sure/Ayet adı). " +
                 "2) REFLECTION: Manevi Değerlendirme & Tavsiye. " +
                 "3) DUA: Özel Dua. " +
                 "Cevabını MUTLAKA şu başlıklarla ayır: AYET:, REFLECTION:, DUA:")
        }
    )

    fun onInputChanged(text: String) {
        _inputText.value = text
    }

    fun quickStart(question: String) {
        _inputText.value = question
        sendMessage()
    }

    fun sendMessage() {
        val text = _inputText.value.trim()
        if (text.isEmpty() || _isLoading.value) return

        val userMessage = ChatMessage(text = text, role = MessageRole.USER)
        _messages.value = _messages.value + userMessage
        _inputText.value = ""
        _isLoading.value = true

        viewModelScope.launch {
            try {
                val response = generativeModel.generateContent(text)
                val aiResponseText = response.text ?: "Özür dilerim, şu an bir yanıt oluşturamadım. Lütfen tekrar dener misin?"
                val structured = parseResponse(aiResponseText)
                
                _messages.value = _messages.value + ChatMessage(
                    text = aiResponseText,
                    role = MessageRole.AI,
                    structuredResponse = structured
                )
            } catch (e: Exception) {
                val errorMsg = when {
                    e.message?.contains("429") == true -> "Çok fazla istek yapıldı. Lütfen biraz bekleyip tekrar dene."
                    e.message?.contains("Unable to resolve host") == true -> "İnternet bağlantını kontrol eder misin?"
                    else -> "Bir hata oluştu: ${e.localizedMessage}"
                }
                _messages.value = _messages.value + ChatMessage(
                    text = errorMsg,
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
            
            if (ayahPart.isNotEmpty() && reflectionPart.isNotEmpty()) {
                ChatResponse(ayahPart, reflectionPart, duaPart)
            } else null
        } catch (e: Exception) {
            null
        }
    }
}
