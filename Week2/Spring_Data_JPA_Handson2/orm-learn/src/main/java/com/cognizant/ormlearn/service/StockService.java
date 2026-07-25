/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.cognizant.ormlearn.service;

import com.cognizant.ormlearn.model.Stock;
import com.cognizant.ormlearn.repository.StockRepository;
import java.util.Date;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockService {
    private static final Logger LOGGER = LoggerFactory.getLogger(StockService.class);
    @Autowired
    private StockRepository stockRepository;

    @Transactional
    public List<Stock> getAllStocksByCode(String code) {
        LOGGER.debug("Inside getAllStocksByCode, code={}", (Object)code);
        return this.stockRepository.findByCode(code);
    }

    @Transactional
    public List<Stock> getStocksInDateRange(String code, Date startDate, Date endDate) {
        LOGGER.debug("Inside getStocksInDateRange, code={}, start={}, end={}", new Object[]{code, startDate, endDate});
        return this.stockRepository.findByCodeAndDateBetween(code, startDate, endDate);
    }

    @Transactional
    public List<Stock> getStocksAboveOpenPrice(double price) {
        LOGGER.debug("Inside getStocksAboveOpenPrice, price={}", (Object)price);
        return this.stockRepository.findByOpenGreaterThan(price);
    }
}
