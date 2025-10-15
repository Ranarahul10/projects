package com.project.learningtogether.service;

import com.project.learningtogether.entity.Note;
import com.project.learningtogether.repository.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class NoteService {
    private final NoteRepository noteRepository;
    private final FileStorageService fileStorageService;
    public NoteService(NoteRepository noteRepository, FileStorageService fileStorageService){
        this.noteRepository = noteRepository; this.fileStorageService = fileStorageService;
    }
    public Note uploadNote(MultipartFile file, String title, Long userId) throws IOException {
        String path = fileStorageService.store(file);
        Note n = new Note();
        n.setTitle(title==null?file.getOriginalFilename():title);
        n.setFilePath(path); n.setContent(null); n.setCreatedBy(userId);
        return noteRepository.save(n);
    }
    public Note getNote(Long id){ return noteRepository.findById(id).orElseThrow(() -> new RuntimeException("Note not found")); }
    public List<Note> listNotesByUser(Long userId){ return noteRepository.findByCreatedBy(userId); }
    public void deleteNote(Long id){ Note n = getNote(id); if(n.getFilePath()!=null) fileStorageService.delete(n.getFilePath()); noteRepository.deleteById(id); }
}
