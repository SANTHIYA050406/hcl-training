package com.hcl.assignment10.patterns;

// Factory: centralizes object creation and hides concrete classes from the caller.
public class NotificationFactory {
    public NotificationChannel create(String type) {
        return switch (type.toLowerCase()) {
            case "email" -> new EmailNotification();
            case "sms" -> new SmsNotificationAdapter(new LegacySmsGateway());
            default -> throw new IllegalArgumentException("Unsupported notification type: " + type);
        };
    }
}