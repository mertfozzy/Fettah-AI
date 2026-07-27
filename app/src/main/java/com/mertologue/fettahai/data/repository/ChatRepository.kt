package com.mertologue.fettahai.data.repository

import com.mertologue.fettahai.BuildConfig
import com.mertologue.fettahai.data.api.GroqApiService
import com.mertologue.fettahai.data.model.GroqRequest
import com.mertologue.fettahai.data.model.GroqResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ChatRepository {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.groq.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(GroqApiService::class.java)

    suspend fun getChatCompletion(request: GroqRequest): GroqResponse {
        val apiKey = BuildConfig.GROQ_API_KEY
        if (apiKey.isBlank()) {
            throw IllegalStateException("GROQ_API_KEY is missing. Please add it to local.properties.")
        }
        val authHeader = "Bearer $apiKey"
        return api.getChatCompletion(authorization = authHeader, request = request)
    }
}
