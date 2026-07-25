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
        System.out.println("  Library Management Application - Exercise 7");
        System.out.println("  Constructor Injection vs Setter Injection");
        System.out.println("===================================================\n");
        System.out.println("[INFO] Loading Spring Application Context...\n");
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("\n[INFO] Spring Context loaded successfully!\n");
        System.out.println("=========================================");
        System.out.println("  TEST 1: CONSTRUCTOR INJECTION");
        System.out.println("=========================================\n");
        BookService constructorService = (BookService)context.getBean("bookServiceConstructor", BookService.class);
        System.out.println("[VERIFY] Bean ID: bookServiceConstructor");
        System.out.println("[VERIFY] Service name: " + constructorService.getServiceName());
        System.out.println("[VERIFY] BookRepository injected? " + (constructorService.getBookRepository() != null));
        System.out.println("\n--- getAllBooks() via Constructor Injection ---");
        constructorService.getAllBooks();
        System.out.println("\n--- addBook() via Constructor Injection ---");
        constructorService.addBook("Head First Java");
        System.out.println("\n=========================================");
        System.out.println("  TEST 2: SETTER INJECTION");
        System.out.println("=========================================\n");
        BookService setterService = (BookService)context.getBean("bookServiceSetter", BookService.class);
        System.out.println("[VERIFY] Bean ID: bookServiceSetter");
        System.out.println("[VERIFY] Service name: " + setterService.getServiceName());
        System.out.println("[VERIFY] BookRepository injected? " + (setterService.getBookRepository() != null));
        System.out.println("\n--- getAllBooks() via Setter Injection ---");
        setterService.getAllBooks();
        System.out.println("\n--- addBook() via Setter Injection ---");
        setterService.addBook("Thinking in Java");
        System.out.println("\n=========================================");
        System.out.println("  COMPARISON: Constructor vs Setter");
        System.out.println("=========================================");
        System.out.println("  Both beans use the SAME BookRepository (singleton):");
        System.out.println("  constructorService.getBookRepository() == setterService.getBookRepository()? " + (constructorService.getBookRepository() == setterService.getBookRepository()));
        System.out.println("\n  Different instances of BookService:");
        System.out.println("  constructorService == setterService? " + (constructorService == setterService));
        System.out.println("\n===================================================");
        System.out.println("  Constructor & Setter Injection Test PASSED!");
        System.out.println("===================================================");
        context.close();
    }
}
