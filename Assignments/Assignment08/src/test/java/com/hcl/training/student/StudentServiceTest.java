package com.hcl.training.student;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock StudentRepository repository;
    @InjectMocks StudentService service;
    @Test
    void returnsStudentWhenRepositoryFindsIt() {
        Student expected = new Student(7L, "Anu", 88);
        when(repository.findById(7L)).thenReturn(Optional.of(expected));
        assertEquals(expected, service.getStudent(7L));
        verify(repository).findById(7L);
        verifyNoMoreInteractions(repository);
    }
    @Test
    void throwsNotFoundWhenRepositoryIsEmpty() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(StudentNotFoundException.class, () -> service.getStudent(9L));
        verify(repository).findById(9L);
    }
    @Test
    void rejectsNonPositiveIdBeforeCallingRepository() {
        assertThrows(IllegalArgumentException.class, () -> service.getStudent(0L));
        verifyNoInteractions(repository);
    }
}