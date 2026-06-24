package com.harshith.notesapi.repository;

import com.harshith.notesapi.entity.Notes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotesReposiotry extends JpaRepository<Notes, Long> {
    List<Notes> findByUserId(Long userId);
}
