package com.assignment.student.dto;

import com.assignment.student.entity.Student;

public class StudentResponse {
    private Long id;
    private String name;
    private String email;
    private Integer age;

    public StudentResponse(Long id, String name, String email, Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public static StudentResponse from(Student student) {
        return new StudentResponse(student.getId(), student.getName(),
                student.getEmail(), student.getAge());
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }
}