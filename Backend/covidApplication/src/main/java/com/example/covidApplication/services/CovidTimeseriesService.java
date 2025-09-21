package com.example.covidApplication.services;

import com.example.covidApplication.entity.CovidTimeseries;
import com.example.covidApplication.repository.CovidTimeseriesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CovidTimeseriesService {

    private final CovidTimeseriesRepository repository;

    public CovidTimeseriesService(CovidTimeseriesRepository repository) {
        this.repository = repository;
    }

    public List<CovidTimeseries> getAllCovidTimeseries() {
        return repository.findAll();
    }
}
