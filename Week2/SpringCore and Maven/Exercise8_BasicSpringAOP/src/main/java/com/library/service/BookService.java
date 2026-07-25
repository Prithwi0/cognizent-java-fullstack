/*
 * Decompiled with CFR 0.152.
 */
package com.library.service;

import com.library.repository.BookRepository;
import java.util.List;

public class BookService {
    private BookRepository bookRepository;

    public void setBookRepository(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void getAllBooks() {
        System.out.println("BookService: Requesting all books from repository...");
        List<String> books = this.bookRepository.findAllBooks();
        System.out.println("BookService: Displaying " + books.size() + " books:");
        for (String book : books) {
            System.out.println("  -> " + book);
        }
    }

    public void addBook(String bookName) {
        System.out.println("BookService: Requesting repository to save book...");
        this.bookRepository.saveBook(bookName);
    }

    public void deleteBook(int bookId) {
        System.out.println("BookService: Attempting to delete book with ID: " + bookId);
        if (bookId <= 0) {
            throw new IllegalArgumentException("Book ID must be positive. Received: " + bookId);
        }
        System.out.println("BookService: Book with ID " + bookId + " deleted successfully.");
    }
}
