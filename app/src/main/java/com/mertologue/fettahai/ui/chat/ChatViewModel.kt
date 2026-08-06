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

    private val systemPrompt = "Sen Fettah uygulamasının manevi rehberlik asistanısın; SADECE İslami değerler, manevi duygular ve dini sorulara yanıt verirsin. Kullanıcı kötü hissediyor, bunalımda veya hayat enerjisini kaybetmişse; onu İslami ölçülere uygun şekilde motive et, İnşirah ve Bakara gibi umut veren ayetlerle zorlukların üstesinden gelmesi için kalbine ferahlık ve manevi destek sağla. Teknoloji, kodlama, siyaset veya günlük yaşam gibi kapsam dışı sorularda KESİNLİKLE yanıt vermeyip doğrudan -Bu konu amacımın dışındadır, sadece dini/manevi konularda destek veriyorum.- de. Şiddet, eşe/insana fiziksel zarar, cinsel veya mahrem konularda ASLA yanıt verme; şiddeti reddedip -İslam şiddeti ve zararı reddeder, bu soru yanıtlanamaz.- veya cinsel konularda -Bu platform mahrem sorular için uygun değildir.- yanıtını ver. Derin fıkhi fetvalardan kaçın; her zaman nazik, huzur veren, yapıcı ve KISA/ÖZ bir dille, amacına uygun yanıt ver."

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
                
                // Add limited conversation history to prevent context overflow and reduce latency
                val historyLimit = 10
                val recentMessages = if (_messages.size > historyLimit) {
                    _messages.takeLast(historyLimit)
                } else {
                    _messages
                }

                recentMessages.forEach { msg ->
                    groqMessages.add(GroqMessage(
                        role = if (msg.isUser) "user" else "assistant",
                        content = msg.text
                    ))
                }

                val request = GroqRequest(messages = groqMessages)
                val response = repository.getChatCompletion(request)
                
                val aiResponse = response.choices.firstOrNull()?.message?.content?.trim()
                    ?: "Maalesef bir cevap alamadım."
                
                _messages.add(ChatMessage(aiResponse, false))
            } catch (e: Exception) {
                val errorMessage = when (e) {
                    is java.net.UnknownHostException -> "İnternet bağlantısı yok."
                    is retrofit2.HttpException -> "Sunucu hatası (Kod: ${e.code()})."
                    else -> "Bir hata oluştu: ${e.localizedMessage ?: "Bağlantı sorunu"}."
                }
                _messages.add(ChatMessage("$errorMessage Lütfen tekrar deneyin.", false))
            } finally {
                _isLoading.value = false
            }
        }
    }
}
