package com.example.covidApplication.controller;

import com.example.covidApplication.entity.CovidTimeseries;
import com.example.covidApplication.repository.CovidTimeseriesRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class CovidTimeseriesController {

    private final CovidTimeseriesRepository repository;

    public CovidTimeseriesController(CovidTimeseriesRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/covid-timeseries")
    public List<CovidTimeseries> getAllTimeseries() {
        return repository.findAll();
    }
}
