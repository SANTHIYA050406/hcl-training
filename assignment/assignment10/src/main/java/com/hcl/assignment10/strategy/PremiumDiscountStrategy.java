package com.hcl.assignment10.strategy;

public class PremiumDiscountStrategy implements DiscountStrategy {
    @Override public double calculateDiscount(double amount) { return amount * 0.15; }
}