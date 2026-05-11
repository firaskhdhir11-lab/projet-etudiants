package org.example.gradingservice.service;

import org.example.gradingservice.client.EtudiantClient;
import org.example.gradingservice.entity.Note;
import org.example.gradingservice.repository.NoteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final EtudiantClient etudiantClient;

    public NoteService(NoteRepository noteRepository, EtudiantClient etudiantClient) {
        this.noteRepository = noteRepository;
        this.etudiantClient = etudiantClient;
    }

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public Note getNoteById(Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Note non trouvée"));
    }

    public List<Note> getNotesByStudent(Long studentId) {
        return noteRepository.findByStudentId(studentId);
    }

    public Note createNote(Note note) {
        try {
            etudiantClient.getEtudiantById(note.getStudentId());
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Etudiant introuvable avec id: " + note.getStudentId());
        }
        return noteRepository.save(note);
    }

    public Note updateNote(Long id, Note noteDetails) {
        Note note = getNoteById(id);
        note.setMatiere(noteDetails.getMatiere());
        note.setValeur(noteDetails.getValeur());
        return noteRepository.save(note);
    }

    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }
}