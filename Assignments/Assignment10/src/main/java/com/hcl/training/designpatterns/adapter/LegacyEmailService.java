package com.hcl.training.designpatterns.adapter;

/** Existing legacy API whose method name/signature cannot be changed. */
public class LegacyEmailService {
    public void sendMail(String address, String body) {
        System.out.println("LEGACY MAIL to " + address + ": " + body);
    }
}