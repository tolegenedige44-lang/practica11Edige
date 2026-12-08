package com.example.prac7restapi.dto;

public record CourseDto(
        Long id,
        String title,
        String category,
        int price
) {
}