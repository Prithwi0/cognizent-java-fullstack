/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.context.support.ClassPathXmlApplicationContext
 */
package com.library;

import com.library.repository.BookRepository;
import com.library.service.BookService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LibraryManagementApplication {
    public static void main(String[] args) {
        System.out.println("===================================================");
        System.out.println("  Library Management Application - Exercise 2");
        System.out.println("  Implementing Dependency Injection (Setter DI)");
        System.out.println("===================================================\n");
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("\n[INFO] Spring Application Context loaded successfully!");
        System.out.println("[INFO] Dependency Injection completed automatically by Spring.\n");
        BookService bookService = (BookService)context.getBean("bookService", BookService.class);
        BookRepository injectedRepo = bookService.getBookRepository();
        if (injectedRepo != null) {
            System.out.println("[VERIFY] SUCCESS: BookRepository is injected into BookService!");
            System.out.println("[VERIFY] Injected object: " + injectedRepo.getClass().getName() + "\n");
        } else {
            System.out.println("[VERIFY] FAILED: BookRepository is NULL \u2014 injection did not work!\n");
        }
        System.out.println("--- Testing getAllBooks() via Dependency Injection ---");
        bookService.getAllBooks();
        System.out.println("\n--- Testing addBook() via Dependency Injection ---");
        bookService.addBook("Design Patterns by GoF");
        System.out.println("\n===================================================");
        System.out.println("  Dependency Injection Test PASSED!");
        System.out.println("  BookRepository was successfully injected into");
        System.out.println("  BookService using XML Setter Injection.");
        System.out.println("===================================================");
        context.close();
    }
}
