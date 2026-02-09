package com.example.tutorial4.controller;

import com.example.tutorial4.model.Student;
import com.example.tutorial4.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public Page<Student> getStudents(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy) {
        return studentService.getAllStudents(page, size, sortBy);
    }
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}
