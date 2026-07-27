package com.mertologue.fettahai.data.api

import com.mertologue.fettahai.data.model.GroqRequest
import com.mertologue.fettahai.data.model.GroqResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface GroqApiService {
    @POST("openai/v1/chat/completions")
    suspend fun getChatCompletion(
        @Header("Authorization") authorization: String,
        @Header("Content-Type") contentType: String = "application/json",
        @Body request: GroqRequest
    ): GroqResponse
}
