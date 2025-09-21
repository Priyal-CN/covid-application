package com.example.covidApplication.services;

import com.example.covidApplication.entity.CountryDaily;
import com.example.covidApplication.repository.CountryDailyRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Map;

@Service
public class CountryDailyService {

    private final CountryDailyRepository repository;

    public CountryDailyService(CountryDailyRepository repository) {
        this.repository = repository;
    }

    public List<CountryDaily> getAllCountryDaily() {
        System.out.println(">>> Fetching CountryDaily from staging_country_daily");
        return repository.findAll();
    }

    public Map<String, Long> getSummary() {
        System.out.println(">>> Calculating summary from staging_country_daily");
        long totalConfirmed = repository.findAll().stream().mapToLong(CountryDaily::getConfirmed).sum();
        long totalDeaths = repository.findAll().stream().mapToLong(CountryDaily::getDeaths).sum();
        long totalRecovered = repository.findAll().stream().mapToLong(CountryDaily::getRecovered).sum();

        return Map.of(
                "totalConfirmed", totalConfirmed,
                "totalDeaths", totalDeaths,
                "totalRecovered", totalRecovered
        );
    }
}
