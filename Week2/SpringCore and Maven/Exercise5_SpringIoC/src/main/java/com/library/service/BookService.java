/*
 * Decompiled with CFR 0.152.
 */
package com.library.service;

import com.library.repository.BookRepository;
import java.util.List;

public class BookService {
    private BookRepository bookRepository;

    public BookService() {
        System.out.println("[IoC] BookService: Constructor called - Bean instantiated by IoC Container.");
    }

    public void setBookRepository(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        System.out.println("[IoC] BookService: setBookRepository() called - Dependency Injected by IoC Container.");
    }

    public BookRepository getBookRepository() {
        return this.bookRepository;
    }

    public void init() {
        System.out.println("[IoC] BookService: init() called - Bean initialization complete.");
        System.out.println("[IoC] BookService: Ready to serve requests.");
    }

    public void cleanup() {
        System.out.println("[IoC] BookService: cleanup() called - Releasing resources.");
    }

    public void getAllBooks() {
        System.out.println("BookService: Delegating to BookRepository to get all books...");
        List<String> books = this.bookRepository.findAllBooks();
        System.out.println("BookService: Received " + books.size() + " books:");
        for (String book : books) {
            System.out.println("  -> " + book);
        }
    }

    public void addBook(String bookName) {
        System.out.println("BookService: Delegating to BookRepository to save the book...");
        this.bookRepository.saveBook(bookName);
    }
}
