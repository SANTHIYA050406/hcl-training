package com.hcl.training.designpatterns.model;

public class Student {
    private final String name;
    private final int age;
    private final String email;

    private Student(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getEmail() { return email; }

    public static class Builder {
        private String name;
        private int age;
        private String email;

        public Builder name(String name) { this.name = name; return this; }
        public Builder age(int age) { this.age = age; return this; }
        public Builder email(String email) { this.email = email; return this; }

        public Student build() {
            if (name == null || name.isBlank()) {
                throw new IllegalStateException("Student name is required");
            }
            if (age < 1 || age > 120) {
                throw new IllegalStateException("Age must be between 1 and 120");
            }
            if (email == null || !email.contains("@")) {
                throw new IllegalStateException("A valid email is required");
            }
            return new Student(this);
        }
    }
}