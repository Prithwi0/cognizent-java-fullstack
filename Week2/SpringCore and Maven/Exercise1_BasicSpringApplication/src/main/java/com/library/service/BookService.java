/*
 * Decompiled with CFR 0.152.
 */
package com.library.service;

public class BookService {
    public void getAllBooks() {
        System.out.println("BookService: Getting all books from the library...");
    }

    public void addBook(String bookName) {
        System.out.println("BookService: Adding book '" + bookName + "' to the library.");
    }
}
