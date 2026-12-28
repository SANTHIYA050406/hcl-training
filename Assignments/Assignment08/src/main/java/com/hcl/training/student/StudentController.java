package com.hcl.training.student;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) { return ResponseEntity.ok(service.getStudent(id)); }
}