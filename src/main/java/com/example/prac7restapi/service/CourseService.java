package com.example.prac7restapi.service;

import com.example.prac7restapi.dto.CourseDto;
import com.example.prac7restapi.repository.CourseJdbcRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseJdbcRepository repository;

    public CourseService(CourseJdbcRepository repository) {
        this.repository = repository;
    }

    public List<CourseDto> findAll(String category, Integer maxPrice) {
        return repository.findAll(category, maxPrice);
    }

    public CourseDto save(CourseDto course) {
        return repository.save(course);
    }
}
