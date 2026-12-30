package com.hcl.assignment10.patterns;

public class EmailNotification implements NotificationChannel {
    @Override public void send(String recipient, String message) {
        System.out.println("Email to " + recipient + ": " + message);
    }
}