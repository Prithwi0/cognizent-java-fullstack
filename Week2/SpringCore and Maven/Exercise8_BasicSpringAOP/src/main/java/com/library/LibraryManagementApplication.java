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
        System.out.println("  Library Management Application - Exercise 8");
        System.out.println("  Implementing Basic AOP with Spring (AspectJ)");
        System.out.println("===================================================\n");
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("[INFO] Spring Context loaded. AOP proxies active.\n");
        BookService bookService = (BookService)context.getBean("bookService", BookService.class);
        System.out.println("==========================================================");
        System.out.println("  TEST 1: getAllBooks() \u2014 @Before, @After, @AfterReturning,");
        System.out.println("          @Around advice in action");
        System.out.println("==========================================================");
        bookService.getAllBooks();
        System.out.println("==========================================================");
        System.out.println("  TEST 2: addBook() \u2014 @Before, @After, @AfterReturning,");
        System.out.println("          @Around advice in action");
        System.out.println("==========================================================");
        bookService.addBook("Spring AOP in Action");
        System.out.println("==========================================================");
        System.out.println("  TEST 3: deleteBook(-1) \u2014 @AfterThrowing advice in action");
        System.out.println("==========================================================");
        try {
            bookService.deleteBook(-1);
        }
        catch (IllegalArgumentException e) {
            System.out.println("[MAIN] Caught exception: " + e.getMessage());
        }
        System.out.println("\n===================================================");
        System.out.println("  Spring AOP Test PASSED!");
        System.out.println("  All 5 advice types demonstrated successfully.");
        System.out.println("===================================================");
        context.close();
    }
}
