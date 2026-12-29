package com.hcl.training.logging;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class EventRequest {
    @NotBlank(message = "Event type is required")
    @Pattern(regexp = "[A-Z_]{3,30}", message = "Event type must contain uppercase letters and underscores")
    private String eventType;

    @NotBlank(message = "Description is required")
    @Size(max = 100, message = "Description must not exceed 100 characters")
    private String description;

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}