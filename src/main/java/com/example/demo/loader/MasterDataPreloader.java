package com.example.demo.loader;

import com.example.demo.service.CountryService;
import com.example.demo.service.CurrencyService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class MasterDataPreloader {

    private final CountryService countryService;
    private final CurrencyService currencyService;

    public MasterDataPreloader(
            CountryService countryService,
            CurrencyService currencyService) {
        this.countryService = countryService;
        this.currencyService = currencyService;
    }

    @PostConstruct
    public void loadAll() {
        countryService.loadAllCountries();
        currencyService.loadAllCurrencies();
        System.out.println("Master data loaded into Redis");
    }
}

