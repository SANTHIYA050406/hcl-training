package com.hcl.training.designpatterns.strategy;

public interface NotificationStrategy {
    void send(String recipient, String message);
}