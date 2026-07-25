/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.DeleteMapping
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package com.library.controller;

import com.library.entity.Book;
import com.library.repository.BookRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/books"})
public class BookController {
    @Autowired
    private BookRepository bookRepository;

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List books = this.bookRepository.findAll();
        return ResponseEntity.ok((Object)books);
    }

    @GetMapping(value={"/{id}"})
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Optional book = this.bookRepository.findById(id);
        if (book.isPresent()) {
            return ResponseEntity.ok(book.get());
        }
        return ResponseEntity.status((HttpStatus)HttpStatus.NOT_FOUND).build();
    }

    @GetMapping(value={"/search"})
    public ResponseEntity<List<Book>> searchBooks(@RequestParam(required=false) String author, @RequestParam(required=false) String title) {
        if (author != null) {
            return ResponseEntity.ok(this.bookRepository.findByAuthor(author));
        }
        if (title != null) {
            return ResponseEntity.ok(this.bookRepository.findByTitleContainingIgnoreCase(title));
        }
        return ResponseEntity.badRequest().build();
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book savedBook = (Book)this.bookRepository.save(book);
        return ResponseEntity.status((HttpStatus)HttpStatus.CREATED).body((Object)savedBook);
    }

    @PutMapping(value={"/{id}"})
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
        Optional optionalBook = this.bookRepository.findById(id);
        if (optionalBook.isPresent()) {
            Book existingBook = (Book)optionalBook.get();
            existingBook.setTitle(bookDetails.getTitle());
            existingBook.setAuthor(bookDetails.getAuthor());
            existingBook.setIsbn(bookDetails.getIsbn());
            existingBook.setPrice(bookDetails.getPrice());
            Book updatedBook = (Book)this.bookRepository.save(existingBook);
            return ResponseEntity.ok((Object)updatedBook);
        }
        return ResponseEntity.status((HttpStatus)HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping(value={"/{id}"})
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        if (this.bookRepository.existsById(id)) {
            this.bookRepository.deleteById(id);
            return ResponseEntity.ok((Object)("Book with ID " + id + " deleted successfully."));
        }
        return ResponseEntity.status((HttpStatus)HttpStatus.NOT_FOUND).body((Object)("Book with ID " + id + " not found."));
    }
}
