/*
 * Decompiled with CFR 0.152.
 */
package com.library.service;

import com.library.repository.BookRepository;
import java.util.List;

public class BookService {
    private BookRepository bookRepository;
    private String serviceName;

    public BookService() {
        System.out.println("[SETTER INJECTION] BookService: Default constructor called.");
        this.serviceName = "DefaultService";
    }

    public BookService(BookRepository bookRepository, String serviceName) {
        this.bookRepository = bookRepository;
        this.serviceName = serviceName;
        System.out.println("[CONSTRUCTOR INJECTION] BookService: Parameterized constructor called.");
        System.out.println("[CONSTRUCTOR INJECTION] BookRepository injected: " + (bookRepository != null));
        System.out.println("[CONSTRUCTOR INJECTION] Service name: " + serviceName);
    }

    public void setBookRepository(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        System.out.println("[SETTER INJECTION] BookService: setBookRepository() called - BookRepository injected.");
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
        System.out.println("[SETTER INJECTION] BookService: setServiceName() called - Value: " + serviceName);
    }

    public BookRepository getBookRepository() {
        return this.bookRepository;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public void getAllBooks() {
        System.out.println("[" + this.serviceName + "] Delegating to BookRepository to get all books...");
        List<String> books = this.bookRepository.findAllBooks();
        System.out.println("[" + this.serviceName + "] Received " + books.size() + " books:");
        for (String book : books) {
            System.out.println("  -> " + book);
        }
    }

    public void addBook(String bookName) {
        System.out.println("[" + this.serviceName + "] Delegating to BookRepository to save...");
        this.bookRepository.saveBook(bookName);
    }
}
