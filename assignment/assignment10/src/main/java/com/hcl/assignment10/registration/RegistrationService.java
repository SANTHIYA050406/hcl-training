package com.hcl.assignment10.registration;

// Coordinates registration; each supporting class has one responsibility.
public class RegistrationService {
    private final UserValidator validator;
    private final UserRepository repository;
    private final EmailSender emailSender;

    public RegistrationService(UserValidator validator, UserRepository repository, EmailSender emailSender) {
        this.validator = validator;
        this.repository = repository;
        this.emailSender = emailSender;
    }

    public void register(String name, String email) {
        validator.validate(name, email);
        repository.save(name, email);
        emailSender.sendWelcomeEmail(email);
    }
}