/*
 * Decompiled with CFR 0.152.
 */
package com.library.service;

import com.library.repository.BookRepository;
import java.util.List;

public class BookService {
    private BookRepository bookRepository;

    public void setBookRepository(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        System.out.println("BookService: BookRepository has been injected via SETTER INJECTION.");
    }

    public BookRepository getBookRepository() {
        return this.bookRepository;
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
