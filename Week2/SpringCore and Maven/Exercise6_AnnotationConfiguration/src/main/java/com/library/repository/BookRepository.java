/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Repository
 */
package com.library.repository;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {
    public BookRepository() {
        System.out.println("[ANNOTATION] BookRepository: Instantiated by Spring via @Repository annotation.");
    }

    public List<String> findAllBooks() {
        System.out.println("BookRepository: Finding all books in the library...");
        List<String> books = Arrays.asList("Spring in Action", "Effective Java", "Clean Code", "Head First Design Patterns", "Java Concurrency in Practice");
        System.out.println("BookRepository: Returned " + books.size() + " books from the database.");
        return books;
    }

    public void saveBook(String bookName) {
        System.out.println("BookRepository: Saving book '" + bookName + "' to the database.");
        System.out.println("BookRepository: Book '" + bookName + "' saved successfully.");
    }
}
