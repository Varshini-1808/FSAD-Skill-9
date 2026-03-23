package com.klu.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.model.Student;
import com.klu.exception.StudentNotFoundException;
import com.klu.exception.InvalidInputException;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        // Check invalid input (text instead of number)
        if (!id.matches("\\d+")) {
            throw new InvalidInputException("Student ID must be a number");
        }

        int studentId = Integer.parseInt(id);

        // Dummy condition (only id=1 exists)
        if (studentId != 1) {
            throw new StudentNotFoundException("Student not found with ID: " + studentId);
        }

        return new Student(1, "Varshini", "CSE");
    }
}