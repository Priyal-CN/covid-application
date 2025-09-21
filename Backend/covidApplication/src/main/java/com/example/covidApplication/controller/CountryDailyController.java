package com.example.covidApplication.controller;

import com.example.covidApplication.entity.CountryDaily;
import com.example.covidApplication.services.CountryDailyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/country-daily")
@CrossOrigin(origins = "http://localhost:5173")
public class CountryDailyController {

    private final CountryDailyService service;

    public CountryDailyController(CountryDailyService service) {
        this.service = service;
    }

    @GetMapping
    public List<CountryDaily> getAllCountryDaily() {
        return service.getAllCountryDaily();
    }

    @GetMapping("/summary")
    public Map<String, Long> getSummary() {
        return service.getSummary();
    }
}
