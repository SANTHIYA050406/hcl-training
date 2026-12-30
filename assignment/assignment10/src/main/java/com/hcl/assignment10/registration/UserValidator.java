package com.hcl.assignment10.registration;

public class UserValidator {
    public void validate(String name, String email) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required");
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            throw new IllegalArgumentException("A valid email is required");
    }
}