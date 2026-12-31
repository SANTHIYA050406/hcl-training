package com.hcl.training.designpatterns.adapter;

import com.hcl.training.designpatterns.strategy.NotificationStrategy;

public class LegacyEmailAdapter implements NotificationStrategy {
    private final LegacyEmailService legacyEmailService;

    public LegacyEmailAdapter(LegacyEmailService legacyEmailService) {
        this.legacyEmailService = legacyEmailService;
    }

    @Override
    public void send(String recipient, String message) {
        legacyEmailService.sendMail(recipient, message);
    }
}