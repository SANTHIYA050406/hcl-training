package com.assignment.student.controller;

import com.assignment.student.dto.StudentPatchRequest;
import com.assignment.student.dto.StudentRequest;
import com.assignment.student.dto.StudentResponse;
import com.assignment.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Students", description = "Operations for managing student records")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    @Operation(summary = "Create a student", description = "Creates a student after validating the request body.")
    public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(request));
    }

    @GetMapping
    @Operation(summary = "Get all students")
    public ResponseEntity<List<StudentResponse>> findAll() {
        return ResponseEntity.ok(studentService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a student by ID")
    public ResponseEntity<StudentResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.findById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Replace a student's details", description = "Replaces all editable student fields.")
    public ResponseEntity<StudentResponse> replace(
            @PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        return ResponseEntity.ok(studentService.replace(id, request));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Partially update a student", description = "Only the supplied fields are changed.")
    public ResponseEntity<StudentResponse> patch(
            @PathVariable Long id, @Valid @RequestBody StudentPatchRequest request) {
        return ResponseEntity.ok(studentService.patch(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a student")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}