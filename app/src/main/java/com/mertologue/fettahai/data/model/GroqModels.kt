package com.mertologue.fettahai.data.model

import com.google.gson.annotations.SerializedName

data class GroqRequest(
    @SerializedName("messages") val messages: List<GroqMessage>,
    @SerializedName("model") val model: String = "llama-3.1-8b-instant"
)

data class GroqMessage(
    @SerializedName("role") val role: String,
    @SerializedName("content") val content: String
)

data class GroqResponse(
    @SerializedName("choices") val choices: List<GroqChoice>
)

data class GroqChoice(
    @SerializedName("message") val message: GroqMessage
)
