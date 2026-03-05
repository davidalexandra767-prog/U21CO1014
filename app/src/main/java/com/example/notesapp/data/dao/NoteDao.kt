package com.example.notesapp.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.notesapp.data.entity.Note

@Dao
interface NoteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note)

    @Update
    suspend fun updateNote(note: Note)

    @Delete
    suspend fun deleteNote(note: Note)

    @Query("SELECT * FROM notes ORDER BY dateCreated DESC")
    fun getAllNotes(): LiveData<List<Note>>

    @Query("SELECT * FROM notes WHERE title LIKE :searchQuery OR description LIKE :searchQuery ORDER BY dateCreated DESC")
    fun searchNotes(searchQuery: String): LiveData<List<Note>>
}
