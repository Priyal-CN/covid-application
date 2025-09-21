package com.example.covidApplication.controller;

import com.example.covidApplication.entity.CountryLatest;
import com.example.covidApplication.services.CountryLatestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/country-latest")
@CrossOrigin(origins = "http://localhost:5173")
public class CountryLatestController {

    private final CountryLatestService service;

    public CountryLatestController(CountryLatestService service) {
        this.service = service;
    }

    @GetMapping
    public List<CountryLatest> getAllCountryLatest() {
        return service.getAllCountryLatest();
    }
}
