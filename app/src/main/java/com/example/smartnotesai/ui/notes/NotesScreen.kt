package com.example.smartnotesai.ui.notes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun NotesScreen(viewModel: NotesViewModel = viewModel(), onAddNoteClick: () -> Unit) {
    val notes by viewModel.notes.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddNoteClick) {
                Text("Add Notes +")
            }
        }
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            items(notes, key = {it.id}) { note ->
                Column(Modifier.padding(8.dp)) {
                    Text("Note: ${note.content}")
                    note.summary?.let {
                        Text("Summary: $it", fontStyle = FontStyle.Italic)
                    }
                }
            }
        }
    }

}