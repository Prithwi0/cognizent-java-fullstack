package com.cognizant.springlearn.service;

import com.cognizant.springlearn.Country;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class CountryService {

    private final List<Country> countries = new CopyOnWriteArrayList<>(List.of(
            new Country("IN", "India"),
            new Country("US", "United States"),
            new Country("UK", "United Kingdom")
    ));

    public List<Country> getAllCountries() {
        return new ArrayList<>(countries);
    }

    public Optional<Country> getCountryByCode(String code) {
        return countries.stream()
                .filter(country -> country.getCode().equalsIgnoreCase(code))
                .findFirst();
    }

    public Country addCountry(Country country) {
        countries.add(country);
        return country;
    }

    public Optional<Country> updateCountry(Country updated) {
        return getCountryByCode(updated.getCode()).map(existing -> {
            existing.setName(updated.getName());
            return existing;
        });
    }

    public boolean deleteCountry(String code) {
        return countries.removeIf(country -> country.getCode().equalsIgnoreCase(code));
    }
}
