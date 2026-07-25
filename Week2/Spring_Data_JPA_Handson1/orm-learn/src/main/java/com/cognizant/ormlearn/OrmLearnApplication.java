/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.boot.SpringApplication
 *  org.springframework.boot.autoconfigure.SpringBootApplication
 *  org.springframework.context.ConfigurableApplicationContext
 */
package com.cognizant.ormlearn;

import com.cognizant.ormlearn.model.Country;
import com.cognizant.ormlearn.service.CountryService;
import com.cognizant.ormlearn.service.exception.CountryNotFoundException;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class OrmLearnApplication {
    private static final Logger LOGGER = LoggerFactory.getLogger(OrmLearnApplication.class);
    private static CountryService countryService;

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(OrmLearnApplication.class, (String[])args);
        countryService = (CountryService)context.getBean(CountryService.class);
        LOGGER.info("Inside main");
        OrmLearnApplication.testDeleteCountry();
    }

    private static void testGetAllCountries() {
        LOGGER.info("Start");
        List<Country> countries = countryService.getAllCountries();
        LOGGER.debug("countries={}", countries);
        LOGGER.info("End");
    }

    private static void testFindCountryByCode() {
        LOGGER.info("Start");
        try {
            Country country = countryService.findCountryByCode("IN");
            LOGGER.debug("Country:{}", (Object)country);
        }
        catch (CountryNotFoundException e) {
            LOGGER.error("CountryNotFoundException: {}", (Object)e.getMessage());
        }
        LOGGER.info("End");
    }

    private static void testAddCountry() {
        LOGGER.info("Start");
        Country newCountry = new Country();
        newCountry.setCode("ZZ");
        newCountry.setName("Test Country");
        LOGGER.debug("Country to add: {}", (Object)newCountry);
        countryService.addCountry(newCountry);
        LOGGER.debug("Country added successfully");
        try {
            Country fetchedCountry = countryService.findCountryByCode("ZZ");
            LOGGER.debug("Verified - Country fetched after add: {}", (Object)fetchedCountry);
        }
        catch (CountryNotFoundException e) {
            LOGGER.error("Verification failed: {}", (Object)e.getMessage());
        }
        LOGGER.info("End");
    }

    private static void testUpdateCountry() {
        LOGGER.info("Start");
        try {
            LOGGER.debug("Updating country ZZ with new name...");
            countryService.updateCountry("ZZ", "Updated Test Country");
            LOGGER.debug("Country updated successfully");
            Country updatedCountry = countryService.findCountryByCode("ZZ");
            LOGGER.debug("Verified country after update: {}", (Object)updatedCountry);
        }
        catch (CountryNotFoundException e) {
            LOGGER.error("CountryNotFoundException: {}", (Object)e.getMessage());
        }
        LOGGER.info("End");
    }

    private static void testDeleteCountry() {
        LOGGER.info("Start");
        LOGGER.debug("Deleting country with code ZZ...");
        countryService.deleteCountry("ZZ");
        LOGGER.debug("Delete operation completed");
        try {
            Country deletedCountry = countryService.findCountryByCode("ZZ");
            LOGGER.debug("Country still exists (unexpected): {}", (Object)deletedCountry);
        }
        catch (CountryNotFoundException e) {
            LOGGER.info("Verified deleted - CountryNotFoundException: {}", (Object)e.getMessage());
        }
        LOGGER.info("End");
    }
}
