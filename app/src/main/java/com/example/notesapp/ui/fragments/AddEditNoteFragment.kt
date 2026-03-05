package com.example.notesapp.ui.fragments

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.notesapp.R
import com.example.notesapp.data.entity.Note
import com.example.notesapp.databinding.FragmentAddEditNoteBinding
import com.example.notesapp.viewmodel.NoteViewModel
import java.text.SimpleDateFormat
import java.util.*

class AddEditNoteFragment : Fragment() {

    private var _binding: FragmentAddEditNoteBinding? = null
    private val binding get() = _binding!!

    private val viewModel: NoteViewModel by viewModels()
    private val args: AddEditNoteFragmentArgs by navArgs()

    private var note: Note? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddEditNoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        note = args.note
        
        setupUI()
        
        binding.fabSave.setOnClickListener {
            saveNote()
        }

        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        if (note != null) {
            setupDeleteMenu()
        }
    }

    private fun setupUI() {
        note?.let {
            binding.etTitle.setText(it.title)
            binding.etDescription.setText(it.description)
            val sdf = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
            binding.tvDate.text = sdf.format(Date(it.dateCreated))
        } ?: run {
            val sdf = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
            binding.tvDate.text = sdf.format(Date())
        }
    }

    private fun setupDeleteMenu() {
        binding.toolbar.inflateMenu(R.menu.menu_delete)
        binding.toolbar.setOnMenuItemClickListener {
            when (it.itemId) {
                R.id.action_delete -> {
                    deleteNote()
                    true
                }
                else -> false
            }
        }
    }

    private fun saveNote() {
        val title = binding.etTitle.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()

        if (title.isEmpty()) {
            Toast.makeText(requireContext(), "Title cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }

        if (note == null) {
            val newNote = Note(title = title, description = description)
            viewModel.insertNote(newNote)
            Toast.makeText(requireContext(), "Note saved", Toast.LENGTH_SHORT).show()
        } else {
            val updatedNote = note!!.copy(title = title, description = description, dateCreated = System.currentTimeMillis())
            viewModel.updateNote(updatedNote)
            Toast.makeText(requireContext(), "Note updated", Toast.LENGTH_SHORT).show()
        }
        findNavController().navigateUp()
    }

    private fun deleteNote() {
        note?.let {
            viewModel.deleteNote(it)
            Toast.makeText(requireContext(), "Note deleted", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
