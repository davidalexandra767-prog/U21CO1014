package com.example.notesapp.repository

import androidx.lifecycle.LiveData
import com.example.notesapp.data.dao.NoteDao
import com.example.notesapp.data.entity.Note

class NoteRepository(private val noteDao: NoteDao) {

    val allNotes: LiveData<List<Note>> = noteDao.getAllNotes()

    suspend fun insertNote(note: Note) {
        noteDao.insertNote(note)
    }

    suspend fun updateNote(note: Note) {
        noteDao.updateNote(note)
    }

    suspend fun deleteNote(note: Note) {
        noteDao.deleteNote(note)
    }

    fun searchNotes(searchQuery: String): LiveData<List<Note>> {
        return noteDao.searchNotes(searchQuery)
    }
}
