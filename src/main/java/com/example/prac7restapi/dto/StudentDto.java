package com.example.prac7restapi.dto;

public record StudentDto(
        Long id,
        String fullName,
        String groupName,
        double gpa
) {
}