package com.example.smartnotesai.data.remote

data class AIRequest(
   // val model: String = "gpt-4o-mini",
    val model: String = "gpt-5-nano",
    val messages: List<Message>
)

data class Message(
    val role: String,
    val content: String
)
