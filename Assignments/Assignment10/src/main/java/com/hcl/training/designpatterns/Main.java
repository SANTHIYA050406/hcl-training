package com.hcl.training.designpatterns;

import com.hcl.training.designpatterns.adapter.LegacyEmailAdapter;
import com.hcl.training.designpatterns.adapter.LegacyEmailService;
import com.hcl.training.designpatterns.factory.NotificationFactory;
import com.hcl.training.designpatterns.model.Student;
import com.hcl.training.designpatterns.repository.InMemoryStudentRepository;
import com.hcl.training.designpatterns.repository.StudentRepository;
import com.hcl.training.designpatterns.strategy.NotificationStrategy;
import com.hcl.training.designpatterns.strategy.StudentService;
import com.hcl.training.designpatterns.validation.StudentValidator;

public class Main {
    public static void main(String[] args) {
        Student student = new Student.Builder()
                .name("Arun Kumar")
                .age(21)
                .email("arun@example.com")
                .build();

        StudentRepository repository = new InMemoryStudentRepository();
        NotificationStrategy email = NotificationFactory.create("EMAIL");
        StudentService emailService =
                new StudentService(repository, email, new StudentValidator());
        emailService.register(student);

        NotificationStrategy sms = NotificationFactory.create("SMS");
        StudentService smsService =
                new StudentService(repository, sms, new StudentValidator());
        smsService.register(new Student.Builder()
                .name("Priya")
                .age(20)
                .email("priya@example.com")
                .build());

        NotificationStrategy legacyAdapter =
                new LegacyEmailAdapter(new LegacyEmailService());
        legacyAdapter.send("admin@example.com", "A new student registered.");

        System.out.println("Student found: " +
                repository.findByEmail("arun@example.com").isPresent());
    }
}