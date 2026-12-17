package com.assignment.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

public class StudentPatchRequest {
    @Pattern(regexp = ".*\\S.*", message = "Name cannot be blank")
    private String name;

    @Email(message = "Enter a valid email address")
    private String email;

    @Min(value = 16, message = "Age must be at least 16")
    private Integer age;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}