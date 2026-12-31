package com.hcl.training.designpatterns.strategy;

import com.hcl.training.designpatterns.model.Student;
import com.hcl.training.designpatterns.repository.StudentRepository;
import com.hcl.training.designpatterns.validation.StudentValidator;

/**
 * Constructor injection: the service receives abstractions/dependencies
 * instead of constructing infrastructure objects itself.
 */
public class StudentService {
    private final StudentRepository repository;
    private final NotificationStrategy notification;
    private final StudentValidator validator;

    public StudentService(StudentRepository repository,
                          NotificationStrategy notification,
                          StudentValidator validator) {
        this.repository = repository;
        this.notification = notification;
        this.validator = validator;
    }

    public void register(Student student) {
        validator.validate(student);
        repository.save(student);
        notification.send(student.getEmail(),
                "Welcome, " + student.getName() + "! Your registration is complete.");
    }
}