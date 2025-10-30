package com.example.smartnotesai.ui.addnote

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddNoteScreen(viewModel: AddNoteViewModel, apiKey: String, onNotesSaved: () -> Boolean) {
    var text by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Enter Note") }
        )
        Button(
            onClick = { viewModel.saveNotes(text, apiKey) },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Save & Summarize")
        }
    }
}
