package com.assignment.student.service;

import com.assignment.student.dto.StudentPatchRequest;
import com.assignment.student.dto.StudentRequest;
import com.assignment.student.dto.StudentResponse;
import com.assignment.student.entity.Student;
import com.assignment.student.exception.StudentNotFoundException;
import com.assignment.student.repository.StudentRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentResponse create(StudentRequest request) {
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("A student with this email already exists");
        }
        Student student = new Student(request.getName(), request.getEmail(), request.getAge());
        return StudentResponse.from(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream().map(StudentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse findById(Long id) {
        return StudentResponse.from(getStudent(id));
    }

    public StudentResponse replace(Long id, StudentRequest request) {
        Student student = getStudent(id);
        if (!student.getEmail().equals(request.getEmail())
                && studentRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("A student with this email already exists");
        }
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setAge(request.getAge());
        return StudentResponse.from(studentRepository.save(student));
    }

    public StudentResponse patch(Long id, StudentPatchRequest request) {
        Student student = getStudent(id);
        if (request.getName() != null) student.setName(request.getName());
        if (request.getEmail() != null) {
            if (!student.getEmail().equals(request.getEmail())
                    && studentRepository.existsByEmail(request.getEmail())) {
                throw new IllegalArgumentException("A student with this email already exists");
            }
            student.setEmail(request.getEmail());
        }
        if (request.getAge() != null) student.setAge(request.getAge());
        return StudentResponse.from(studentRepository.save(student));
    }

    public void delete(Long id) {
        Student student = getStudent(id);
        studentRepository.delete(student);
    }

    private Student getStudent(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }
}