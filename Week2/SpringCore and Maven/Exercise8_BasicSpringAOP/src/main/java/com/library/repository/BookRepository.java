/*
 * Decompiled with CFR 0.152.
 */
package com.library.repository;

import java.util.Arrays;
import java.util.List;

public class BookRepository {
    private String repositoryName;

    public void setRepositoryName(String repositoryName) {
        this.repositoryName = repositoryName;
    }

    public String getRepositoryName() {
        return this.repositoryName;
    }

    public List<String> findAllBooks() {
        System.out.println("BookRepository [" + this.repositoryName + "]: Finding all books...");
        List<String> books = Arrays.asList("Spring in Action", "Effective Java", "Clean Code", "Head First Design Patterns", "Java Concurrency in Practice");
        System.out.println("BookRepository [" + this.repositoryName + "]: Returned " + books.size() + " books.");
        return books;
    }

    public void saveBook(String bookName) {
        System.out.println("BookRepository [" + this.repositoryName + "]: Saving '" + bookName + "'...");
        System.out.println("BookRepository [" + this.repositoryName + "]: Book saved successfully.");
    }
}
