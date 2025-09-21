package com.example.covidApplication.services;

import com.example.covidApplication.entity.DayWise;
import com.example.covidApplication.repository.DayWiseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DayWiseService {

    private final DayWiseRepository repository;

    public DayWiseService(DayWiseRepository repository) {
        this.repository = repository;
    }

    public List<DayWise> getAllDayWise() {
        return repository.findAll();
    }
}
