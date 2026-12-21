package com.daily.day30;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void shouldReturnStudentNameWhenStudentExists() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(new Student(1L, "Arun")));

        assertEquals("Arun", studentService.getStudentName(1L));
        verify(studentRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenStudentDoesNotExist() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> studentService.getStudentName(99L));
        verify(studentRepository).findById(99L);
    }
}