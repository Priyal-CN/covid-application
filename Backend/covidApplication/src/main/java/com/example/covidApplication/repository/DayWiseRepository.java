package com.example.covidApplication.repository;

import com.example.covidApplication.entity.DayWise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DayWiseRepository extends JpaRepository<DayWise, Long> {
}
