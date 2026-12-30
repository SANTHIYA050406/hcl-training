package com.hcl.assignment10.patterns;

// Builder: makes construction of an object with optional fields readable.
public class StudentReport {
    private final String studentName;
    private final String course;
    private final int score;
    private final String remarks;

    private StudentReport(Builder builder) {
        this.studentName = builder.studentName;
        this.course = builder.course;
        this.score = builder.score;
        this.remarks = builder.remarks;
    }

    public static class Builder {
        private final String studentName;
        private String course = "Not assigned";
        private int score;
        private String remarks = "No remarks";

        public Builder(String studentName) {
            if (studentName == null || studentName.isBlank()) throw new IllegalArgumentException("Student name is required");
            this.studentName = studentName;
        }
        public Builder course(String course) { this.course = course; return this; }
        public Builder score(int score) {
            if (score < 0 || score > 100) throw new IllegalArgumentException("Score must be 0-100");
            this.score = score; return this;
        }
        public Builder remarks(String remarks) { this.remarks = remarks; return this; }
        public StudentReport build() { return new StudentReport(this); }
    }

    @Override public String toString() {
        return "StudentReport{studentName='" + studentName + "', course='" + course
                + "', score=" + score + ", remarks='" + remarks + "'}";
    }
}