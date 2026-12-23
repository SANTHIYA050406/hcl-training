package com.daily.day32;

/**
 * Calculates a student's course fee from the number of registered credits.
 *
 * Fee rule:
 * Total fee = fixed registration fee + (number of credits * fee per credit)
 */
public class FeeCalculator {
    private static final int REGISTRATION_FEE = 500;
    private static final int FEE_PER_CREDIT = 750;
    private static final int MIN_CREDITS = 1;
    private static final int MAX_CREDITS = 30;

    public int calculateFee(int credits) {
        if (credits < MIN_CREDITS || credits > MAX_CREDITS) {
            throw new IllegalArgumentException(
                    "Credits must be between " + MIN_CREDITS + " and " + MAX_CREDITS
            );
        }
        return REGISTRATION_FEE + (credits * FEE_PER_CREDIT);
    }
}