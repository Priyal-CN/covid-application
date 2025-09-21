package com.example.covidApplication.services;

import com.example.covidApplication.entity.CountryLatest;
import com.example.covidApplication.repository.CountryLatestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryLatestService {

    private final CountryLatestRepository repository;

    public CountryLatestService(CountryLatestRepository repository) {
        this.repository = repository;
    }

    public List<CountryLatest> getAllCountryLatest() {
        return repository.findAll();
    }
}
