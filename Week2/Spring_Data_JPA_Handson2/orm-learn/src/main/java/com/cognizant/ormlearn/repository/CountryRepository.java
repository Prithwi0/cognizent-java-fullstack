/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.cognizant.ormlearn.repository;

import com.cognizant.ormlearn.model.Country;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryRepository
extends JpaRepository<Country, String> {
    public List<Country> findByNameContaining(String var1);

    public List<Country> findAllByOrderByNameAsc();

    public List<Country> findByNameStartingWith(String var1);
}
