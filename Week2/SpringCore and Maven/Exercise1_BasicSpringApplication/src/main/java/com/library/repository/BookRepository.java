/*
 * Decompiled with CFR 0.152.
 */
package com.library.repository;

public class BookRepository {
    public void findAllBooks() {
        System.out.println("BookRepository: Finding all books in the library...");
        System.out.println("BookRepository: Returned 5 books from the database.");
    }

    public void saveBook(String bookName) {
        System.out.println("BookRepository: Saving book '" + bookName + "' to the database.");
    }
}
