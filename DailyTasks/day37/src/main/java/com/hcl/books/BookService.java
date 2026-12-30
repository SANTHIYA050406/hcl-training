package com.hcl.books;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private static final Logger log = LoggerFactory.getLogger(BookService.class);
    private final ConcurrentHashMap<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public Book create(Book request) {
        long id = sequence.incrementAndGet();
        Book saved = new Book(id, request.title(), request.author(), EmailMasker.mask(request.contactEmail()));
        books.put(id, saved);
        log.atInfo().addKeyValue("bookId", id).addKeyValue("contactEmail", saved.contactEmail())
                .log("Book created");
        return saved;
    }

    public List<Book> findAll() { return List.copyOf(books.values()); }

    public Book findById(long id) {
        Book book = books.get(id);
        if (book == null) {
            log.atWarn().addKeyValue("bookId", id).log("Book not found");
            throw new BookNotFoundException(id);
        }
        return book;
    }

    public void delete(long id) {
        if (books.remove(id) == null) throw new BookNotFoundException(id);
        log.atInfo().addKeyValue("bookId", id).log("Book deleted");
    }
}