package com.hcl.training.designpatterns.strategy;

public class SmsNotification implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("SMS to " + recipient + ": " + message);
    }
}