package com.example.prac7restapi.dto;

public record NoteDto(
        Long id,
        String title,
        String content
) {
}