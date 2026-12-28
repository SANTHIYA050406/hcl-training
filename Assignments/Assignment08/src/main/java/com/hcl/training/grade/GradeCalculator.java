package com.hcl.training.grade;
public class GradeCalculator {
    public String calculateGrade(int marks) {
        if (marks < 0 || marks > 100) throw new IllegalArgumentException("Marks must be between 0 and 100");
        if (marks < 50) return "F";
        if (marks < 75) return "C";
        return "A";
    }
}