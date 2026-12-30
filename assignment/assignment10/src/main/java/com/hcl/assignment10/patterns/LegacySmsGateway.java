package com.hcl.assignment10.patterns;

// Simulates an older third-party API with a different method signature.
public class LegacySmsGateway {
    public void deliverText(String phoneNumber, String text) {
        System.out.println("Legacy SMS to " + phoneNumber + ": " + text);
    }
}