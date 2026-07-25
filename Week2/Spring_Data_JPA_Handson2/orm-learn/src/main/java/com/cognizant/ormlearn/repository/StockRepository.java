/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.cognizant.ormlearn.repository;

import com.cognizant.ormlearn.model.Stock;
import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepository
extends JpaRepository<Stock, Integer> {
    public List<Stock> findByCode(String var1);

    public List<Stock> findByCodeAndDateBetween(String var1, Date var2, Date var3);

    public List<Stock> findByOpenGreaterThan(double var1);
}
