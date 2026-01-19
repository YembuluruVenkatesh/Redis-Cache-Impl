package com.example.demo.service;

import com.example.demo.entity.Country;
import com.example.demo.repository.CountryRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryService {

    private final CountryRepository repo;

    public CountryService(CountryRepository repo) {
        this.repo = repo;
    }

    @Cacheable(value = "masterData", key = "'countries:all'", sync = true)
    public List<Country> loadAllCountries() {
        System.out.println("Loading countries from DB");
        return repo.findAll();
    }
}

