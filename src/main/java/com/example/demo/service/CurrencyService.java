package com.example.demo.service;

import com.example.demo.entity.Currency;
import com.example.demo.repository.CurrencyRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CurrencyService {

    private final CurrencyRepository repo;

    public CurrencyService(CurrencyRepository repo) {
        this.repo = repo;
    }

    @Cacheable(value = "masterData", key = "'currencies:all'", sync = true)
    public List<Currency> loadAllCurrencies() {
        System.out.println("Loading currencies from DB");
        return repo.findAll();
    }
}
