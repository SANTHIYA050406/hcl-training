package com.hcl.books;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class BookHealthIndicator implements HealthIndicator {
    private final BookService bookService;
    public BookHealthIndicator(BookService bookService) { this.bookService = bookService; }

    @Override
    public Health health() {
        try {
            int bookCount = bookService.findAll().size();
            return Health.up().withDetail("component", "books-api")
                    .withDetail("storedBooks", bookCount).build();
        } catch (Exception exception) {
            return Health.down(exception).withDetail("component", "books-api").build();
        }
    }
}