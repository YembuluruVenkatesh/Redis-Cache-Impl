package com.example.demo.controller;

import com.example.demo.entity.Country;
import com.example.demo.entity.Currency;
import com.example.demo.service.CountryService;
import com.example.demo.service.CurrencyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/masters")
public class MasterController {

    private final CountryService countryService;
    private final CurrencyService currencyService;

    public MasterController(
            CountryService countryService,
            CurrencyService currencyService) {
        this.countryService = countryService;
        this.currencyService = currencyService;
    }

    @GetMapping("/countries")
    public List<Country> countries() {
        return countryService.loadAllCountries();
    }

    @GetMapping("/currencies")
    public List<Currency> currencies() {
        return currencyService.loadAllCurrencies();
    }
}

