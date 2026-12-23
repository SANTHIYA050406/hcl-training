package com.daily.day32;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FeeCalculatorTest {
    private final FeeCalculator calculator = new FeeCalculator();

    @ParameterizedTest(name = "credits={0} should produce fee={1}")
    @CsvSource({
            "1, 1250",    // minimum valid credits
            "2, 2000",
            "3, 2750",
            "5, 4250",
            "8, 6500",
            "12, 9500",
            "15, 11750",
            "18, 14000",
            "25, 19250",
            "29, 22250",
            "30, 23000"   // maximum valid credits
    })
    void shouldCalculateFeeForNormalAndBoundaryValues(int credits, int expectedFee) {
        assertEquals(expectedFee, calculator.calculateFee(credits));
    }

    @ParameterizedTest(name = "credits={0} should be rejected")
    @ValueSource(ints = {0, -1, -10, 31, 40, 100})
    void shouldThrowExceptionForInvalidCredits(int credits) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(credits)
        );
        assertTrue(exception.getMessage().contains("Credits must be between 1 and 30"));
    }

    @Test
    void shouldReturnMinimumFeeForOneCredit() {
        assertEquals(1250, calculator.calculateFee(1));
    }

    @Test
    void shouldReturnMaximumFeeForThirtyCredits() {
        assertEquals(23000, calculator.calculateFee(30));
    }
}