package com.daily.day29;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {
    private final GradeCalculator calculator = new GradeCalculator();

    @ParameterizedTest
    @CsvSource({
        "100, A",
        "90, A",
        "89, B",
        "80, B",
        "79, C",
        "70, C",
        "69, D",
        "60, D",
        "59, F",
        "0, F"
    })
    void shouldReturnExpectedGrade(int mark, String expectedGrade) {
        assertEquals(expectedGrade, calculator.calculateGrade(mark));
    }

    @ParameterizedTest
    @CsvSource({"-1", "101"})
    void shouldRejectMarksOutsideValidRange(int mark) {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrade(mark));
    }
}