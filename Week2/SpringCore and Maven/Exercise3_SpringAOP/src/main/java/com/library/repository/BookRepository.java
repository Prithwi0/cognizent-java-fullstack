/*
 * Decompiled with CFR 0.152.
 */
package com.library.repository;

import java.util.Arrays;
import java.util.List;

public class BookRepository {
    public List<String> findAllBooks() {
        System.out.println("BookRepository: Finding all books in the library...");
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        List<String> books = Arrays.asList("Spring in Action", "Effective Java", "Clean Code", "Head First Design Patterns", "Java Concurrency in Practice");
        System.out.println("BookRepository: Returned " + books.size() + " books from the database.");
        return books;
    }

    public void saveBook(String bookName) {
        System.out.println("BookRepository: Saving book '" + bookName + "' to the database.");
        try {
            Thread.sleep(50L);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("BookRepository: Book '" + bookName + "' saved successfully.");
    }
}
