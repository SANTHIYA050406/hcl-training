package com.daily.day30;

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public String getStudentName(long id) {
        return studentRepository.findById(id)
                .map(Student::getName)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }
}