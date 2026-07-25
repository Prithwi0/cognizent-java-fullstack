/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Service
 */
package com.library.service;

import com.library.repository.BookRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    private BookRepository bookRepository;

    public BookService() {
        System.out.println("[ANNOTATION] BookService: Instantiated by Spring via @Service annotation.");
    }

    @Autowired
    public void setBookRepository(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        System.out.println("[ANNOTATION] BookService: BookRepository auto-injected via @Autowired.");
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
