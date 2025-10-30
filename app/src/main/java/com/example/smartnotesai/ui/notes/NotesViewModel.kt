package com.example.smartnotesai.ui.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartnotesai.data.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(private val repo: NoteRepository) : ViewModel() {
    val notes = repo.getAllNotes().stateIn( //converting it into stateFlow
        viewModelScope,          // Keep it alive while ViewModel is alive
        SharingStarted.Lazily,   // Only start collecting when someone is observing
        emptyList()              // Start with empty notes
    )
}