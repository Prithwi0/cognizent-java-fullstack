package com.cognizant.springlearn;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

@SpringBootApplication
public class SpringLearnApplication {

    private static final Logger LOGGER = LoggerFactory.getLogger(SpringLearnApplication.class);

    public static void main(String[] args) throws ParseException {
        LOGGER.info("START");
        SpringApplication.run(SpringLearnApplication.class, args);
        
        displayDate();
        displayCountry();
        displayCountries();
        verifyScope();
        
        LOGGER.info("END");
    }

    public static void displayDate() throws ParseException {
        LOGGER.info("START");
        ApplicationContext context = new ClassPathXmlApplicationContext("date-format.xml");
        SimpleDateFormat format = context.getBean("dateFormat", SimpleDateFormat.class);
        Date date = format.parse("31/12/2018");
        LOGGER.debug("Formatted Date: {}", date);
        LOGGER.info("END");
    }

    public static void displayCountry() {
        LOGGER.info("START");
        ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");
        Country country = context.getBean("country", Country.class);
        LOGGER.debug("Country: {}", country.toString());
        LOGGER.info("END");
    }

    public static void displayCountries() {
        LOGGER.info("START");
        ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");
        ArrayList<?> countries = context.getBean("countryList", ArrayList.class);
        LOGGER.debug("Country List: {}", countries);
        LOGGER.info("END");
    }
    
    public static void verifyScope() {
        LOGGER.info("START");
        ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");
        
        Country countrySingleton1 = context.getBean("country", Country.class);
        Country countrySingleton2 = context.getBean("country", Country.class);
        LOGGER.debug("Singleton Instance 1 hashCode: {}", countrySingleton1.hashCode());
        LOGGER.debug("Singleton Instance 2 hashCode: {}", countrySingleton2.hashCode());
        
        Country countryPrototype1 = context.getBean("countryPrototype", Country.class);
        Country countryPrototype2 = context.getBean("countryPrototype", Country.class);
        LOGGER.debug("Prototype Instance 1 hashCode: {}", countryPrototype1.hashCode());
        LOGGER.debug("Prototype Instance 2 hashCode: {}", countryPrototype2.hashCode());
        LOGGER.info("END");
    }
}