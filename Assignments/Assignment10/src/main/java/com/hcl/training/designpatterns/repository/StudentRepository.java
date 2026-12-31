package com.hcl.training.designpatterns.repository;

import com.hcl.training.designpatterns.model.Student;

import java.util.Optional;

public interface StudentRepository {
    void save(Student student);
    Optional<Student> findByEmail(String email);
}