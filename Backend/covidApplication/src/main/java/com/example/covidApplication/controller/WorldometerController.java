package com.example.covidApplication.controller;

import com.example.covidApplication.entity.Worldometer;
import com.example.covidApplication.services.WorldometerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/worldometer")
@CrossOrigin(origins = "http://localhost:5173")
public class WorldometerController {

    private final WorldometerService service;

    public WorldometerController(WorldometerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Worldometer> getAllWorldometer() {
        return service.getAllWorldometer();
    }
}
