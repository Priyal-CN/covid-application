package com.example.covidApplication.controller;

import com.example.covidApplication.entity.DayWise;
import com.example.covidApplication.services.DayWiseService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/day-wise")
@CrossOrigin(origins = "http://localhost:5173") // ✅ allow React frontend
public class DayWiseController {

    private final DayWiseService service;

    public DayWiseController(DayWiseService service) {
        this.service = service;
    }

    @GetMapping
    public List<DayWise> getAllDayWise() {
        return service.getAllDayWise();
    }
}
