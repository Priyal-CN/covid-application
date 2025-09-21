package com.example.covidApplication.services;

import com.example.covidApplication.entity.UsaCounty;
import com.example.covidApplication.repository.UsaCountyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsaCountyService {

    private final UsaCountyRepository repository;

    public UsaCountyService(UsaCountyRepository repository) {
        this.repository = repository;
    }

    // Fetch all USA county records
    public List<UsaCounty> getAllUsaCounties() {
        return repository.findAll();
    }

    // Optional: You can add summary methods, like total confirmed, deaths, etc.
}
