package com.hcl.training.designpatterns.strategy;

public class EmailNotification implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("EMAIL to " + recipient + ": " + message);
    }
}