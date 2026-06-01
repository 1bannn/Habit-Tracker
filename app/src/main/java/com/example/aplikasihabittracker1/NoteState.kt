package com.example.aplikasihabittracker1

import androidx.compose.runtime.mutableStateListOf

data class Note(
    val id: Int,
    val title: String,
    val description: String
)

object NoteState {
    val notes = mutableStateListOf<Note>()
    private var nextId = 0

    fun addNote(title: String, description: String) {
        notes.add(Note(id = nextId++, title = title, description = description))
    }

    fun deleteNote(id: Int) {
        notes.removeAll { it.id == id }
    }
}