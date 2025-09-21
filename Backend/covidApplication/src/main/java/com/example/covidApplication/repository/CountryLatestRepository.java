package com.example.covidApplication.repository;

import com.example.covidApplication.entity.CountryLatest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryLatestRepository extends JpaRepository<CountryLatest, Long> {
}
