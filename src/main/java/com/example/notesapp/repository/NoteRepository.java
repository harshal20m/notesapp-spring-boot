package com.example.notesapp.repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.example.notesapp.model.Note;

@Repository
public class NoteRepository {
    private List<Note> notes = new ArrayList<>();
    private AtomicLong idGenerator = new AtomicLong(1);

    // Initialize with some sample notes
    public NoteRepository() {
        notes.add(new Note(idGenerator.getAndIncrement(), "Welcome", "Welcome to your notes app!"));
        notes.add(new Note(idGenerator.getAndIncrement(), "Shopping List", "Milk, Bread, Eggs"));
    }

    public List<Note> findAll() {
        return new ArrayList<>(notes);
    }

    public Note findById(Long id) {
        return notes.stream()
                .filter(note -> note.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Note save(Note note) {
        if (note.getId() == null) {
            // New note
            note.setId(idGenerator.getAndIncrement());
            notes.add(note);
        } else {
            // Update existing note
            for (int i = 0; i < notes.size(); i++) {
                if (notes.get(i).getId().equals(note.getId())) {
                    note.setUpdatedAt(LocalDateTime.now());
                    notes.set(i, note);
                    break;
                }
            }
        }
        return note;
    }

    public boolean deleteById(Long id) {
        return notes.removeIf(note -> note.getId().equals(id));
    }

    public List<Note> findByTitleContaining(String keyword) {
        return notes.stream()
                .filter(note -> note.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}
