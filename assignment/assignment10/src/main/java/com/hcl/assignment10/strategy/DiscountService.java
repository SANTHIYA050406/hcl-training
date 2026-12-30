package com.hcl.assignment10.strategy;

// Constructor injection: depends on the abstraction, not a concrete strategy.
public class DiscountService {
    private final DiscountStrategy strategy;
    public DiscountService(DiscountStrategy strategy) { this.strategy = strategy; }
    public double finalPrice(double amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        return amount - strategy.calculateDiscount(amount);
    }
}