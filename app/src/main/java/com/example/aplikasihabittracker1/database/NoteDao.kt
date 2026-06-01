package com.example.aplikasihabittracker1.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Insert
    suspend fun insertNote(note: NoteEntity)

    @Delete
    suspend fun deleteNote(note: NoteEntity)

    @Query("SELECT * FROM notes WHERE username = :username")
    fun getNotesForUser(username: String): Flow<List<NoteEntity>>
}