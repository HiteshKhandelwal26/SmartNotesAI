package com.example.smartnotesai.data.remote

import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST


interface AIService {
    @POST("chat/completions")
    suspend fun summarizeNote(
        @Header("Authorization") apiKey: String,
        @Body request: AIRequest
    ): AIResponse
}
