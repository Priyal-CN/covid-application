package com.example.covidApplication.controller;

import com.example.covidApplication.entity.UsaCounty;
import com.example.covidApplication.services.UsaCountyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usa-county")
@CrossOrigin(origins = "http://localhost:5173")
public class UsaCountyController {

    private final UsaCountyService service;

    public UsaCountyController(UsaCountyService service) {
        this.service = service;
    }

    // GET all counties
    @GetMapping
    public List<UsaCounty> getAllCounties() {
        return service.getAllUsaCounties();
    }
}
