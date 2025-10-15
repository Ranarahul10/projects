package com.project.learningtogether.repository;

import com.project.learningtogether.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByCreatedBy(Long userId);
}
