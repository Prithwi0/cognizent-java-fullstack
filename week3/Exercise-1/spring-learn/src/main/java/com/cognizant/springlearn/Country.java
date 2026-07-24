package com.cognizant.springlearn;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Country {
    private static final Logger LOGGER = LoggerFactory.getLogger(Country.class);
    private String code;
    private String name;

    public Country() {
        LOGGER.info("START");
        LOGGER.debug("Inside Country Constructor");
        LOGGER.info("END");
    }

    public String getCode() {
        LOGGER.info("START");
        LOGGER.info("END");
        return code;
    }

    public void setCode(String code) {
        LOGGER.info("START");
        this.code = code;
        LOGGER.info("END");
    }

    public String getName() {
        LOGGER.info("START");
        LOGGER.info("END");
        return name;
    }

    public void setName(String name) {
        LOGGER.info("START");
        this.name = name;
        LOGGER.info("END");
    }

    @Override
    public String toString() {
        LOGGER.info("START");
        String result = "Country [code=" + code + ", name=" + name + "]";
        LOGGER.info("END");
        return result;
    }
}