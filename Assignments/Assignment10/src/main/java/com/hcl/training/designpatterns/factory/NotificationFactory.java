package com.hcl.training.designpatterns.factory;

import com.hcl.training.designpatterns.strategy.EmailNotification;
import com.hcl.training.designpatterns.strategy.NotificationStrategy;
import com.hcl.training.designpatterns.strategy.SmsNotification;

public final class NotificationFactory {
    private NotificationFactory() { }

    public static NotificationStrategy create(String channel) {
        if (channel == null) throw new IllegalArgumentException("Channel is required");
        return switch (channel.trim().toUpperCase()) {
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SmsNotification();
            default -> throw new IllegalArgumentException("Unsupported channel: " + channel);
        };
    }
}