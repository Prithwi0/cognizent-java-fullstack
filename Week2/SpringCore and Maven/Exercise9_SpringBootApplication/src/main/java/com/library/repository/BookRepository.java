/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.library.repository;

import com.library.entity.Book;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository
extends JpaRepository<Book, Long> {
    public List<Book> findByAuthor(String var1);

    public List<Book> findByTitleContainingIgnoreCase(String var1);
}
