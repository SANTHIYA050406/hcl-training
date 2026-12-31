package com.hcl.training.designpatterns;

import com.hcl.training.designpatterns.model.Student;
import com.hcl.training.designpatterns.repository.InMemoryStudentRepository;
import com.hcl.training.designpatterns.strategy.NotificationStrategy;
import com.hcl.training.designpatterns.strategy.StudentService;
import com.hcl.training.designpatterns.validation.StudentValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {
    @Test
    void registersStudentAndSendsNotification() {
        var repository = new InMemoryStudentRepository();
        var sent = new StringBuilder();
        NotificationStrategy notification =
                (recipient, message) -> sent.append(recipient).append(":").append(message);
        var service = new StudentService(repository, notification, new StudentValidator());
        var student = new Student.Builder()
                .name("Meena").age(22).email("meena@example.com").build();

        service.register(student);

        assertTrue(repository.findByEmail("meena@example.com").isPresent());
        assertTrue(sent.toString().contains("meena@example.com"));
        assertTrue(sent.toString().contains("Welcome, Meena"));
    }

    @Test
    void rejectsInvalidStudentBeforeSaving() {
        var repository = new InMemoryStudentRepository();
        var service = new StudentService(repository, (to, message) -> { },
                new StudentValidator());
        // The builder accepts a non-empty address containing '@'; the validator
        // applies the stricter email format rule during registration.
        var invalid = new Student.Builder()
                .name("Kiran").age(19).email("not-an-email@").build();

        assertThrows(IllegalArgumentException.class, () -> service.register(invalid));
        assertFalse(repository.findByEmail("not-an-email@").isPresent());
    }
}