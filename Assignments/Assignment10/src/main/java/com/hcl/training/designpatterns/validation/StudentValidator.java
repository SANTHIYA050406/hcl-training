package com.hcl.training.designpatterns.validation;

import com.hcl.training.designpatterns.model.Student;

public class StudentValidator {
    public void validate(Student student) {
        if (student == null) throw new IllegalArgumentException("Student cannot be null");
        if (student.getName() == null || student.getName().isBlank())
            throw new IllegalArgumentException("Student name is required");
        if (student.getAge() < 1 || student.getAge() > 120)
            throw new IllegalArgumentException("Student age is invalid");
        if (student.getEmail() == null || !student.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))
            throw new IllegalArgumentException("Student email is invalid");
    }
}