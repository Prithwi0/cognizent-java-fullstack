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
        System.out.println("  Library Management Application - Exercise 6");
        System.out.println("  Configuring Beans with Annotations");
        System.out.println("===================================================\n");
        System.out.println("[INFO] Loading Spring Context with Component Scanning...\n");
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("\n[INFO] Spring Context loaded successfully with annotations!\n");
        System.out.println("--- Beans discovered by Component Scanning ---");
        String[] beanNames = context.getBeanDefinitionNames();
        System.out.println("Total beans registered: " + beanNames.length);
        for (String beanName : beanNames) {
            System.out.println("  -> Bean: " + beanName + " | Type: " + context.getBean(beanName).getClass().getSimpleName());
        }
        System.out.println("\n--- Retrieving Beans ---");
        BookService bookService = (BookService)context.getBean("bookService", BookService.class);
        System.out.println("[VERIFY] BookService bean retrieved successfully.");
        BookRepository bookRepository = (BookRepository)context.getBean("bookRepository", BookRepository.class);
        System.out.println("[VERIFY] BookRepository bean retrieved successfully.");
        System.out.println("\n--- Verifying @Autowired Injection ---");
        boolean isInjected = bookService.getBookRepository() != null;
        System.out.println("[VERIFY] BookRepository injected into BookService via @Autowired? " + isInjected);
        boolean isSameInstance = bookService.getBookRepository() == bookRepository;
        System.out.println("[VERIFY] Same instance (singleton)? " + isSameInstance);
        System.out.println("\n--- Testing getAllBooks() ---");
        bookService.getAllBooks();
        System.out.println("\n--- Testing addBook() ---");
        bookService.addBook("Spring Annotations in Action");
        System.out.println("\n===================================================");
        System.out.println("  Annotation-Based Configuration Test PASSED!");
        System.out.println("  @Repository, @Service, @Autowired all working.");
        System.out.println("  No <bean> definitions needed in XML!");
        System.out.println("===================================================");
        context.close();
    }
}
