package com.klu.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.model.Student;
import com.klu.exception.*;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {

        // Invalid input check
        if (id <= 0) {
            throw new InvalidInputException("Invalid student ID. ID must be greater than 0");
        }

        // Simulated data
        if (id == 1) {
            return new Student(1, "Deepak", "CSE");
        }

        // If not found
        throw new StudentNotFoundException("Student not found with ID: " + id);
    }
}