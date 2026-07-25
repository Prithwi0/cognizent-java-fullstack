/*
 * Decompiled with CFR 0.152.
 */
package com.library.repository;

import java.util.Arrays;
import java.util.List;

public class BookRepository {
    public BookRepository() {
        System.out.println("[IoC] BookRepository: Constructor called - Bean instantiated by IoC Container.");
    }

    public void init() {
        System.out.println("[IoC] BookRepository: init() called - Bean initialization complete.");
        System.out.println("[IoC] BookRepository: Database connection simulated.");
    }

    public void cleanup() {
        System.out.println("[IoC] BookRepository: cleanup() called - Releasing resources.");
        System.out.println("[IoC] BookRepository: Database connection closed.");
    }

    public List<String> findAllBooks() {
        System.out.println("BookRepository: Finding all books in the library...");
        List<String> books = Arrays.asList("Spring in Action", "Effective Java", "Clean Code", "Head First Design Patterns", "Java Concurrency in Practice");
        System.out.println("BookRepository: Returned " + books.size() + " books from the database.");
        return books;
    }

    public void saveBook(String bookName) {
        System.out.println("BookRepository: Saving book '" + bookName + "' to the database.");
        System.out.println("BookRepository: Book '" + bookName + "' saved successfully.");
    }
}
