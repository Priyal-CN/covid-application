package com.example.covidApplication.repository;

import com.example.covidApplication.entity.Worldometer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorldometerRepository extends JpaRepository<Worldometer, Long> {
}
