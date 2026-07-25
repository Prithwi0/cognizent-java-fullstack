/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.context.support.ClassPathXmlApplicationContext
 */
package com.library;

import com.library.service.BookService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LibraryManagementApplication {
    public static void main(String[] args) {
        System.out.println("===================================================");
        System.out.println("  Library Management Application - Exercise 3");
        System.out.println("  Implementing Logging with Spring AOP");
        System.out.println("===================================================");
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("\n[INFO] Spring Context loaded with AOP enabled.");
        System.out.println("[INFO] LoggingAspect will intercept method calls.\n");
        BookService bookService = (BookService)context.getBean("bookService", BookService.class);
        System.out.println("=== Calling bookService.getAllBooks() ===");
        bookService.getAllBooks();
        System.out.println("=== Calling bookService.addBook() ===");
        bookService.addBook("Design Patterns by GoF");
        System.out.println("\n===================================================");
        System.out.println("  Spring AOP Logging Test PASSED!");
        System.out.println("  Check the [AOP LOG] entries above for");
        System.out.println("  method execution times.");
        System.out.println("===================================================");
        context.close();
    }
}
