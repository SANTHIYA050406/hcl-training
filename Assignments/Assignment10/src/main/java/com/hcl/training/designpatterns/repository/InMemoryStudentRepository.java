package com.hcl.training.designpatterns.repository;

import com.hcl.training.designpatterns.model.Student;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryStudentRepository implements StudentRepository {
    private final Map<String, Student> students = new HashMap<>();

    @Override
    public void save(Student student) {
        students.put(student.getEmail(), student);
    }

    @Override
    public Optional<Student> findByEmail(String email) {
        return Optional.ofNullable(students.get(email));
    }
}