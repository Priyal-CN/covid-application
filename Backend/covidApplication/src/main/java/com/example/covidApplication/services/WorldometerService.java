package com.example.covidApplication.services;

import com.example.covidApplication.entity.Worldometer;
import com.example.covidApplication.repository.WorldometerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WorldometerService {

    private final WorldometerRepository repository;

    public WorldometerService(WorldometerRepository repository) {
        this.repository = repository;
    }

    public List<Worldometer> getAllWorldometer() {
        return repository.findAll();
    }
}
