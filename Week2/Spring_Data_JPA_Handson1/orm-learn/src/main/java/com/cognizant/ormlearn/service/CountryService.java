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

import com.cognizant.ormlearn.model.Country;
import com.cognizant.ormlearn.repository.CountryRepository;
import com.cognizant.ormlearn.service.exception.CountryNotFoundException;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CountryService {
    private static final Logger LOGGER = LoggerFactory.getLogger(CountryService.class);
    @Autowired
    private CountryRepository countryRepository;

    @Transactional
    public List<Country> getAllCountries() {
        LOGGER.debug("Inside getAllCountries");
        return this.countryRepository.findAll();
    }

    @Transactional
    public Country findCountryByCode(String countryCode) throws CountryNotFoundException {
        LOGGER.debug("Inside findCountryByCode, countryCode={}", (Object)countryCode);
        Optional result = this.countryRepository.findById(countryCode);
        if (!result.isPresent()) {
            LOGGER.error("Country not found for code: {}", (Object)countryCode);
            throw new CountryNotFoundException("Country not found for code: " + countryCode);
        }
        Country country = (Country)result.get();
        LOGGER.debug("Country found: {}", (Object)country);
        return country;
    }

    @Transactional
    public void addCountry(Country country) {
        LOGGER.debug("Inside addCountry, country={}", (Object)country);
        this.countryRepository.save(country);
        LOGGER.debug("Country added successfully");
    }

    @Transactional
    public void updateCountry(String code, String name) throws CountryNotFoundException {
        LOGGER.debug("Inside updateCountry, code={}, newName={}", (Object)code, (Object)name);
        Optional result = this.countryRepository.findById(code);
        if (!result.isPresent()) {
            LOGGER.error("Country not found for code: {}", (Object)code);
            throw new CountryNotFoundException("Country not found for code: " + code);
        }
        Country country = (Country)result.get();
        LOGGER.debug("Country before update: {}", (Object)country);
        country.setName(name);
        this.countryRepository.save(country);
        LOGGER.debug("Country updated successfully: {}", (Object)country);
    }

    @Transactional
    public void deleteCountry(String code) {
        LOGGER.debug("Inside deleteCountry, code={}", (Object)code);
        this.countryRepository.deleteById(code);
        LOGGER.debug("Country with code {} deleted successfully", (Object)code);
    }
}
