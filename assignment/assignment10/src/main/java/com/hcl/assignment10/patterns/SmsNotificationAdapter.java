package com.hcl.assignment10.patterns;

// Adapter: converts NotificationChannel calls to the legacy API.
public class SmsNotificationAdapter implements NotificationChannel {
    private final LegacySmsGateway gateway;
    public SmsNotificationAdapter(LegacySmsGateway gateway) { this.gateway = gateway; }
    @Override public void send(String recipient, String message) {
        gateway.deliverText(recipient, message);
    }
}