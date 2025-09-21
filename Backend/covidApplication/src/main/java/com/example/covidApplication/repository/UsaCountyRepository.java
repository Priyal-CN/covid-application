package com.example.covidApplication.repository;

import com.example.covidApplication.entity.UsaCounty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsaCountyRepository extends JpaRepository<UsaCounty, Long> {
    // Optional: You can add custom queries if needed
}
