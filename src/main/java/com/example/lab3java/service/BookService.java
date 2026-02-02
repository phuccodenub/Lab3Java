package com.example.lab3java.service;

import com.example.lab3java.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    // In-memory store for the CRUD demo.
    private final List<Book> books = new CopyOnWriteArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    public Optional<Book> findById(long id) {
        return books.stream()
                .filter(book -> book.getId() != null && book.getId() == id)
                .findFirst();
    }

    public Book save(Book book) {
        long id = idGenerator.incrementAndGet();
        Book saved = new Book(id, normalize(book.getTitle()), normalize(book.getAuthor()), book.getPrice());
        books.add(saved);
        return saved;
    }

    public boolean update(Book book) {
        if (book.getId() == null) {
            return false;
        }
        Optional<Book> existing = findById(book.getId());
        if (existing.isEmpty()) {
            return false;
        }
        Book target = existing.get();
        target.setTitle(normalize(book.getTitle()));
        target.setAuthor(normalize(book.getAuthor()));
        target.setPrice(book.getPrice());
        return true;
    }

    public void delete(long id) {
        books.removeIf(book -> book.getId() != null && book.getId() == id);
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim();
    }
}
