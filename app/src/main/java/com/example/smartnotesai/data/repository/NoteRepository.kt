package com.example.smartnotesai.data.repository

import android.util.Log
import com.example.smartnotesai.data.local.Note
import com.example.smartnotesai.data.local.NoteDao
import com.example.smartnotesai.data.remote.AIRequest
import com.example.smartnotesai.data.remote.AIResponse
import com.example.smartnotesai.data.remote.AIService
import com.example.smartnotesai.data.remote.Message
import com.example.smartnotesai.utils.ApiResult
import retrofit2.HttpException
import javax.inject.Inject

class NoteRepository @Inject constructor(val aiService: AIService, val dao: NoteDao) {

    fun getAllNotes() = dao.getAllNotes()

    suspend fun addNote(content: String, apiKey: String) {
        try {
            //Saving the basic note fist
            val note = Note(content = content)
            dao.insertNote(note)
            //Summarize the notes
            val request = AIRequest(
                messages = listOf(
                    Message("user", "Summarize this note: $content")
                )
            )
            val apiKey = ""
            val response = aiService.summarizeNote("Bearer $apiKey", request)
            val summary = response.choices.firstOrNull()?.message?.content ?: ""
            dao.insertNote(note.copy(summary = summary))
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            Log.e("API_ERROR", "HTTP ${e.code()} - ${errorBody}")
        }
    }
}