package com.hcl.training.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EventService {
    private static final Logger log = LoggerFactory.getLogger(EventService.class);

    public String recordEvent(EventRequest request) {
        log.info("Processing event eventType={}", request.getEventType());

        if ("SIMULATE_FAILURE".equals(request.getEventType())) {
            throw new IllegalStateException("Demonstration service failure");
        }

        log.debug("Event processing completed eventType={}", request.getEventType());
        return "Event accepted";
    }
}