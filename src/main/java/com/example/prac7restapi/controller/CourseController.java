package com.example.prac7restapi.controller;

import com.example.prac7restapi.dto.CourseDto;
import com.example.prac7restapi.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<CourseDto> getAll(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer maxPrice) {

        return courseService.findAll(category, maxPrice);
    }

    @PostMapping
    public ResponseEntity<CourseDto> create(
            @RequestBody CourseDto course) {

        CourseDto saved = courseService.save(course);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }
}
