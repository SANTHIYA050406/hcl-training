package com.hcl.training.grade;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
class GradeCalculatorTest {
    private final GradeCalculator calculator = new GradeCalculator();
    @ParameterizedTest
    @CsvSource({"0,F","49,F","50,C","74,C","75,A","100,A"})
    void calculatesBoundaryGrades(int marks, String expected) { assertEquals(expected, calculator.calculateGrade(marks)); }
    @ParameterizedTest
    @CsvSource({"-1","101"})
    void rejectsMarksOutsideRange(int marks) { assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrade(marks)); }
    @Test
    void rejectsInvalidInputWithUsefulMessage() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrade(101));
        assertEquals("Marks must be between 0 and 100", error.getMessage());
    }
}