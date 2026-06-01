package com.example.aplikasihabittracker1

import android.content.Context
import com.example.aplikasihabittracker1.database.*
import kotlinx.coroutines.flow.Flow

class AppRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val userDao = db.userDao()
    private val noteDao = db.noteDao()
    private val habitCheckDao = db.habitCheckDao()

    // ── Auth ──────────────────────────────────────────
    suspend fun signUp(username: String, email: String, password: String): Boolean {
        return try {
            userDao.insertUser(UserEntity(username, email, password))
            true
        } catch (e: Exception) {
            false // username already taken
        }
    }

    suspend fun login(username: String, password: String): Boolean {
        return userDao.login(username, password) != null
    }

    // ── Notes ─────────────────────────────────────────
    fun getNotes(username: String): Flow<List<NoteEntity>> =
        noteDao.getNotesForUser(username)

    suspend fun addNote(username: String, title: String, description: String) {
        noteDao.insertNote(
            NoteEntity(username = username, title = title, description = description)
        )
    }

    suspend fun deleteNote(note: NoteEntity) {
        noteDao.deleteNote(note)
    }

    // ── Habit Checks ──────────────────────────────────
    suspend fun isChecked(
        username: String,
        category: String,
        title: String,
        day: Int
    ): Boolean {
        val key = "${username}_${category}_${title}_${day}"
        return habitCheckDao.getCheck(key)?.isChecked ?: false
    }

    suspend fun toggleCheck(
        username: String,
        category: String,
        title: String,
        day: Int
    ) {
        val key = "${username}_${category}_${title}_${day}"
        val current = habitCheckDao.getCheck(key)?.isChecked ?: false
        habitCheckDao.setCheck(HabitCheckEntity(key, !current))
    }
}