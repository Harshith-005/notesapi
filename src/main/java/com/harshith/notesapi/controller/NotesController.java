package com.harshith.notesapi.controller;

import com.harshith.notesapi.dto.NotesDto;
import com.harshith.notesapi.dto.UserDto;
import com.harshith.notesapi.service.NotesService;
import lombok.AllArgsConstructor;
import org.apache.catalina.LifecycleState;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@AllArgsConstructor
public class NotesController {

    private final NotesService notesService;

    @PutMapping()
    public NotesDto createNotes(@RequestBody NotesDto notesDto) {
        return notesService.createNote(notesDto);
    }

    @GetMapping()
    public NotesDto getNotes(@PathVariable Long id){
        return notesService.getNotesByid(id);
    }

    @GetMapping("/{id}")
    public List<NotesDto> getAllNotes(@PathVariable Long id){
        return notesService.getAllNotes();
    }
    @PutMapping("/{id}")
    public NotesDto updateNotes(@PathVariable Long id, @RequestBody NotesDto notesDto) {
        return notesService.updateNote(notesDto, id);
    }

    public String deleteNotes(@PathVariable Long id){
        return notesService.deleteNote(id);
    }


}
