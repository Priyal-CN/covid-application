package com.example.covidApplication.repository;

import com.example.covidApplication.entity.CountryDaily;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryDailyRepository extends JpaRepository<CountryDaily, Long> {
}
