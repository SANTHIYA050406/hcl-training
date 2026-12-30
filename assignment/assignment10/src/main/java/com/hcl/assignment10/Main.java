package com.hcl.assignment10;

import com.hcl.assignment10.registration.*;
import com.hcl.assignment10.strategy.*;
import com.hcl.assignment10.patterns.*;

public class Main {
    public static void main(String[] args) {
        RegistrationService registration = new RegistrationService(
                new UserValidator(), new UserRepository(), new EmailSender());
        registration.register("Anu", "anu@example.com");

        DiscountService regular = new DiscountService(new RegularDiscountStrategy());
        DiscountService premium = new DiscountService(new PremiumDiscountStrategy());
        System.out.printf("Regular customer price: %.2f%n", regular.finalPrice(1000));
        System.out.printf("Premium customer price: %.2f%n", premium.finalPrice(1000));

        NotificationFactory factory = new NotificationFactory();
        factory.create("email").send("student@example.com", "Your result is ready");
        factory.create("sms").send("9876543210", "Your result is ready");

        StudentReport report = new StudentReport.Builder("Anu")
                .course("Java Design Patterns").score(92).remarks("Excellent work").build();
        System.out.println(report);
    }
}