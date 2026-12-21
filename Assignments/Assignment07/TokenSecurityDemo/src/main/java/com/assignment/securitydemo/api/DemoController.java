package com.assignment.securitydemo.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class DemoController {
    @GetMapping("/api/public/info")
    public Map<String, String> publicInfo() {
        return Map.of("message", "This endpoint is public.", "access", "no token required");
    }

    @GetMapping("/api/student/profile")
    public Map<String, String> studentProfile() {
        return Map.of("message", "Authenticated user can access this student resource.");
    }

    @GetMapping("/api/admin/dashboard")
    public Map<String, String> adminDashboard() {
        return Map.of("message", "Only users with ADMIN role can access this dashboard.");
    }
}