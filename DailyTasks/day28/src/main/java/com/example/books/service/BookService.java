package com.example.books.service;

import com.example.books.dto.BookPatchRequest;
import com.example.books.dto.BookRequest;
import com.example.books.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final ConcurrentHashMap<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public List<Book> findAll(String title, String author) {
        return books.values().stream()
                .filter(book -> title == null || book.title().toLowerCase().contains(title.toLowerCase()))
                .filter(book -> author == null || book.author().toLowerCase().contains(author.toLowerCase()))
                .sorted(Comparator.comparing(Book::id))
                .toList();
    }

    public Book findById(Long id) {
        Book book = books.get(id);
        if (book == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
        return book;
    }

    public Book create(BookRequest request) {
        long id = idGenerator.incrementAndGet();
        Book book = new Book(id, request.title().trim(), request.author().trim(), clean(request.isbn()));
        books.put(id, book);
        return book;
    }

    public Book replace(Long id, BookRequest request) {
        findById(id);
        Book updated = new Book(id, request.title().trim(), request.author().trim(), clean(request.isbn()));
        books.put(id, updated);
        return updated;
    }

    public Book patch(Long id, BookPatchRequest request) {
        Book current = findById(id);
        String title = request.title() == null ? current.title() : requireText(request.title(), "Title");
        String author = request.author() == null ? current.author() : requireText(request.author(), "Author");
        String isbn = request.isbn() == null ? current.isbn() : clean(request.isbn());
        Book updated = new Book(id, title, author, isbn);
        books.put(id, updated);
        return updated;
    }

    public void delete(Long id) {
        if (books.remove(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
    }

    private String clean(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private String requireText(String value, String field) {
        if (value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " cannot be blank");
        }
        return value.trim();
    }
}