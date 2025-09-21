package com.example.covidApplication.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "staging_country_daily")
public class CountryDaily {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "country_region")
    private String countryRegion;

    @Column(name = "confirmed")
    private Long confirmed;

    @Column(name = "deaths")
    private Long deaths;

    @Column(name = "recovered")
    private Long recovered;

    @Column(name = "active")
    private Long active;

    @Column(name = "new_cases")
    private Long newCases;

    @Column(name = "new_deaths")
    private Long newDeaths;

    @Column(name = "new_recovered")
    private Long newRecovered;

    @Column(name = "who_region")
    private String whoRegion;

    // Getters and Setters...

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getCountryRegion() {
        return countryRegion;
    }

    public Long getConfirmed() {
        return confirmed;
    }

    public Long getDeaths() {
        return deaths;
    }

    public Long getRecovered() {
        return recovered;
    }

    public Long getActive() {
        return active;
    }

    public Long getNewCases() {
        return newCases;
    }

    public Long getNewDeaths() {
        return newDeaths;
    }

    public Long getNewRecovered() {
        return newRecovered;
    }

    public String getWhoRegion() {
        return whoRegion;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setCountryRegion(String countryRegion) {
        this.countryRegion = countryRegion;
    }

    public void setConfirmed(Long confirmed) {
        this.confirmed = confirmed;
    }

    public void setDeaths(Long deaths) {
        this.deaths = deaths;
    }

    public void setRecovered(Long recovered) {
        this.recovered = recovered;
    }

    public void setActive(Long active) {
        this.active = active;
    }

    public void setNewCases(Long newCases) {
        this.newCases = newCases;
    }

    public void setNewDeaths(Long newDeaths) {
        this.newDeaths = newDeaths;
    }

    public void setNewRecovered(Long newRecovered) {
        this.newRecovered = newRecovered;
    }

    public void setWhoRegion(String whoRegion) {
        this.whoRegion = whoRegion;
    }
}
