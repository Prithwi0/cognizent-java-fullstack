package com.cognizant.springlearn.service;

import com.cognizant.springlearn.Country;
import com.cognizant.springlearn.service.exception.CountryNotFoundException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CountryService {

    private static final String COUNTRY_XML = "country.xml";

    public Country getCountry(String code) {
        ApplicationContext context = new ClassPathXmlApplicationContext(COUNTRY_XML);
        ArrayList<Country> countryList = context.getBean("countryList", ArrayList.class);
        return countryList.stream()
                .filter(country -> country.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElseThrow(() -> new CountryNotFoundException("Country not found"));
    }

    public List<Country> getAllCountries() {
        ApplicationContext context = new ClassPathXmlApplicationContext(COUNTRY_XML);
        return context.getBean("countryList", ArrayList.class);
    }
}
