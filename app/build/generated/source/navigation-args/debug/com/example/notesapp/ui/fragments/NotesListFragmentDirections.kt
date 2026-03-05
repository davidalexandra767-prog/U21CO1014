package com.example.notesapp.ui.fragments

import android.os.Bundle
import android.os.Parcelable
import androidx.navigation.NavDirections
import com.example.notesapp.R
import com.example.notesapp.`data`.entity.Note
import java.io.Serializable
import kotlin.Int
import kotlin.String
import kotlin.Suppress

public class NotesListFragmentDirections private constructor() {
  private data class ActionNotesListFragmentToAddEditNoteFragment(
    public val title: String,
    public val note: Note? = null,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_notesListFragment_to_addEditNoteFragment

    public override val arguments: Bundle
      @Suppress("CAST_NEVER_SUCCEEDS")
      get() {
        val result = Bundle()
        if (Parcelable::class.java.isAssignableFrom(Note::class.java)) {
          result.putParcelable("note", this.note as Parcelable?)
        } else if (Serializable::class.java.isAssignableFrom(Note::class.java)) {
          result.putSerializable("note", this.note as Serializable?)
        }
        result.putString("title", this.title)
        return result
      }
  }

  public companion object {
    public fun actionNotesListFragmentToAddEditNoteFragment(title: String, note: Note? = null):
        NavDirections = ActionNotesListFragmentToAddEditNoteFragment(title, note)
  }
}
