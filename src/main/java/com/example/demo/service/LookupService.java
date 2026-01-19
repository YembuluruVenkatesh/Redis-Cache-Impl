package com.example.demo.service;

import com.example.demo.entity.Country;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.stream.Collectors;

@Service
public class LookupService {

    private final CountryService countryService;

    public LookupService(CountryService countryService) {
        this.countryService = countryService;
    }

    @Cacheable(value = "masterData", key = "'countries:codeMap'", sync = true)
    public Map<String, String> loadCountryCodeMap() {

        return countryService.loadAllCountries()
                .stream()
                .collect(Collectors.toMap(
                        Country::getCode,
                        Country::getName
                ));
    }

    public String getCountryName(String code) {
        return loadCountryCodeMap().get(code);
    }
}
