package com.example.prac7restapi.service;

import com.example.prac7restapi.dto.StudentDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final List<StudentDto> students = new ArrayList<>();
    private long idCounter = 1;

    public List<StudentDto> findAll() {
        return students;
    }

    public Optional<StudentDto> findById(Long id) {
        return students.stream()
                .filter(student -> student.id().equals(id))
                .findFirst();
    }

    public StudentDto save(StudentDto student) {
        StudentDto newStudent = new StudentDto(
                idCounter++,
                student.fullName(),
                student.groupName(),
                student.gpa()
        );

        students.add(newStudent);
        return newStudent;
    }

    public Optional<StudentDto> update(Long id, StudentDto updatedStudent) {
        Optional<StudentDto> existing = findById(id);

        if (existing.isEmpty()) {
            return Optional.empty();
        }

        StudentDto newStudent = new StudentDto(
                id,
                updatedStudent.fullName(),
                updatedStudent.groupName(),
                updatedStudent.gpa()
        );

        students.set(students.indexOf(existing.get()), newStudent);
        return Optional.of(newStudent);
    }

    public boolean deleteById(Long id) {
        return students.removeIf(student -> student.id().equals(id));
    }
}