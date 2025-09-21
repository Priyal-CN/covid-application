package com.example.covidApplication.repository;

import com.example.covidApplication.entity.CovidTimeseries;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CovidTimeseriesRepository extends JpaRepository<CovidTimeseries, Long> {
}
