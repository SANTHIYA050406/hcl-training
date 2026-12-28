package com.hcl.training.student;
import org.springframework.stereotype.Service;
@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) { this.repository = repository; }
    public Student getStudent(Long id) {
        if (id == null || id <= 0) throw new IllegalArgumentException("Student id must be positive");
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }
}