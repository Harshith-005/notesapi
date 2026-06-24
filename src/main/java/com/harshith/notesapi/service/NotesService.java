package com.harshith.notesapi.service;

import com.harshith.notesapi.dto.NotesDto;
import com.harshith.notesapi.entity.Notes;
import com.harshith.notesapi.repository.NotesReposiotry;
import com.harshith.notesapi.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class NotesService {
    private final NotesReposiotry notesReposiotry;
    private final ModelMapper modelMapper;

    public NotesDto createNote(NotesDto notesDto){
        Notes notes = modelMapper.map(notesDto,Notes.class);
        Notes savedNotes = notesReposiotry.save(notes);
        return modelMapper.map(savedNotes,NotesDto.class);
    }

    public NotesDto getNotesByid(Long id)
    {
        if(notesReposiotry.findById(id).isPresent())
        {
            Notes notes = notesReposiotry.findById(id).get();
            return modelMapper.map(notes,NotesDto.class);
        }
        else {
            return null;
        }
    }

    public List<NotesDto> getAllNotes()
    {
        List<Notes> notes = notesReposiotry.findAll();
        return notes.stream().map(note -> modelMapper.map(note, NotesDto.class)).toList();
    }

    public NotesDto updateNote(NotesDto notesDto, Long id)
    {
        Notes exist = notesReposiotry.findById(id).orElseThrow(()-> new com.harshith.notesapi.exception.ResourceNotFoundException("User with id " + id + " does not exist"));
        modelMapper.map(notesDto,exist);
        Notes updatedNotes = notesReposiotry.save(exist);
        return modelMapper.map(updatedNotes,NotesDto.class);
    }

    public String deleteNote(Long id)
    {
        if(notesReposiotry.findById(id).isPresent())
        {
            notesReposiotry.deleteById(id);
            return "Note with id " + id + " has been deleted";
        }
        else{
            throw new com.harshith.notesapi.exception.ResourceNotFoundException("User with id " + id + " does not exist");
        }
    }
}
