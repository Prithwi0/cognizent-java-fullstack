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
        System.out.println("  Library Management Application - Exercise 1");
        System.out.println("  Configuring a Basic Spring Application");
        System.out.println("===================================================");
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("\n[INFO] Spring Application Context loaded successfully!\n");
        BookService bookService = (BookService)context.getBean("bookService", BookService.class);
        System.out.println("[INFO] BookService bean retrieved from Spring IoC container.");
        BookRepository bookRepository = (BookRepository)context.getBean("bookRepository", BookRepository.class);
        System.out.println("[INFO] BookRepository bean retrieved from Spring IoC container.");
        System.out.println("\n--- Testing BookService ---");
        bookService.getAllBooks();
        bookService.addBook("Spring in Action");
        System.out.println("\n--- Testing BookRepository ---");
        bookRepository.findAllBooks();
        bookRepository.saveBook("Effective Java");
        System.out.println("\n===================================================");
        System.out.println("  Spring Application Context Test PASSED!");
        System.out.println("===================================================");
        context.close();
    }
}
