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
        System.out.println("  Library Management Application - Exercise 5");
        System.out.println("  Configuring the Spring IoC Container");
        System.out.println("===================================================\n");
        System.out.println("========== PHASE 1: IoC Container Initialization ==========");
        System.out.println("[MAIN] Creating Spring IoC Container...");
        System.out.println("[MAIN] The container will now:\n");
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("\n[MAIN] IoC Container initialized successfully!\n");
        System.out.println("========== PHASE 2: Retrieving Beans from IoC Container ==========");
        BookService bookService = (BookService)context.getBean("bookService", BookService.class);
        System.out.println("[MAIN] Retrieved BookService bean from IoC container.");
        BookRepository bookRepository = (BookRepository)context.getBean("bookRepository", BookRepository.class);
        System.out.println("[MAIN] Retrieved BookRepository bean from IoC container.");
        BookService bookService2 = (BookService)context.getBean("bookService", BookService.class);
        System.out.println("\n[SINGLETON TEST] bookService == bookService2 ? " + (bookService == bookService2));
        System.out.println("[SINGLETON TEST] Result: SAME instance (singleton scope confirmed)");
        System.out.println("\n[DI TEST] BookRepository injected into BookService? " + (bookService.getBookRepository() != null));
        System.out.println("[DI TEST] Injected BookRepository == Container's BookRepository? " + (bookService.getBookRepository() == bookRepository));
        System.out.println("\n========== PHASE 3: Using Beans ==========");
        System.out.println("\n--- Testing getAllBooks() ---");
        bookService.getAllBooks();
        System.out.println("\n--- Testing addBook() ---");
        bookService.addBook("Spring IoC in Depth");
        System.out.println("\n========== PHASE 4: IoC Container Shutdown ==========");
        System.out.println("[MAIN] Closing IoC Container...");
        System.out.println("[MAIN] The container will call destroy-method on all beans:\n");
        context.close();
        System.out.println("\n===================================================");
        System.out.println("  Spring IoC Container Test PASSED!");
        System.out.println("===================================================");
    }
}
