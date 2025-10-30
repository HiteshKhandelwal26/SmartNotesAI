package com.example.smartnotesai.ui

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smartnotesai.ui.addnote.AddNoteScreen
import com.example.smartnotesai.ui.addnote.AddNoteViewModel
import com.example.smartnotesai.ui.notes.NotesScreen
import com.example.smartnotesai.ui.notes.NotesViewModel

@Composable
fun AINotesApp() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "notes")
    {
        composable("notes")
        {
            val viewModel: NotesViewModel = hiltViewModel()
            NotesScreen(
                viewModel = viewModel,
                onAddNoteClick = { navController.navigate("add_note") }
            )
        }
        composable("add_note")
        {
            val viewModel: AddNoteViewModel = hiltViewModel()
            AddNoteScreen(
                viewModel, "", onNotesSaved = { navController.popBackStack() }
            )
        }
    }
}