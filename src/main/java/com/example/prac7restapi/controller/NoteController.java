package com.example.prac7restapi.controller;

import com.example.prac7restapi.dto.NoteDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/notes")
public class NoteController {

    private final List<NoteDto> notes = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @GetMapping
    public List<NoteDto> getAllNotes() {
        return notes;
    }

    @PostMapping
    public ResponseEntity<NoteDto> createNote(@RequestBody NoteDto note) {
        NoteDto newNote = new NoteDto(
                idCounter.getAndIncrement(),
                note.title(),
                note.content()
        );

        notes.add(newNote);

        return ResponseEntity.status(HttpStatus.CREATED).body(newNote);
    }
}