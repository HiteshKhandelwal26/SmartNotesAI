package com.example.smartnotesai.ui.addnote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartnotesai.data.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddNoteViewModel @Inject constructor(val repository: NoteRepository) : ViewModel() {

    fun saveNotes(content: String, apiKey: String) {
        viewModelScope.launch {
            repository.addNote(content, apiKey)
        }
    }
}