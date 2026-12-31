package com.hcl.training.designpatterns.srp;

import com.hcl.training.designpatterns.model.Student;

/**
 * Intentionally poorly designed example for SRP analysis.
 * It validates, persists, and sends email in one class.
 */
public class StudentRegistrationManagerBefore {
    public void register(Student student) {
        if (student.getName() == null || student.getName().isBlank()) {
            throw new IllegalArgumentException("Student name is required");
        }
        // Database responsibility (represented here by a console message).
        System.out.println("Saving student to database: " + student.getName());
        // Email responsibility (represented here by a console message).
        System.out.println("Sending welcome email to: " + student.getEmail());
    }
}