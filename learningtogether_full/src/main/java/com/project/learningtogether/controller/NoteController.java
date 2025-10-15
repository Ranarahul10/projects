package com.project.learningtogether.controller;

import com.project.learningtogether.entity.Note;
import com.project.learningtogether.service.NoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/notes")
public class NoteController {
    private final NoteService noteService;
    public NoteController(NoteService noteService){ this.noteService = noteService; }

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file,
                                    @RequestParam(value = "title", required = false) String title,
                                    Principal principal) throws Exception {
        Long userId = null;
        if (principal != null) {
            try { userId = Long.parseLong(principal.getName()); } catch (Exception ignored) {}
        }
        Note n = noteService.uploadNote(file, title, userId);
        return ResponseEntity.ok(Map.of("id", n.getId(), "filePath", n.getFilePath()));
    }

    @GetMapping("/{id}") public ResponseEntity<?> get(@PathVariable Long id){ return ResponseEntity.ok(noteService.getNote(id)); }
    @GetMapping("/user/{userId}") public ResponseEntity<List<Note>> listByUser(@PathVariable Long userId){ return ResponseEntity.ok(noteService.listNotesByUser(userId)); }
    @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){ noteService.deleteNote(id); return ResponseEntity.ok(Map.of("deleted", true)); }
}
