package com.example.covidApplication.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "staging_day_wise")
public class DayWise {

    @Id
    @Column(name = "date")
    private LocalDate date;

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

    @Column(name = "deaths_100_cases")
    private Double deaths100Cases;

    @Column(name = "recovered_100_cases")
    private Double recovered100Cases;

    @Column(name = "deaths_100_recovered")
    private Double deaths100Recovered;

    @Column(name = "no_of_countries")
    private Integer noOfCountries;

    // getters and setters


    public LocalDate getDate() {
        return date;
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

    public Double getDeaths100Cases() {
        return deaths100Cases;
    }

    public Double getRecovered100Cases() {
        return recovered100Cases;
    }

    public Double getDeaths100Recovered() {
        return deaths100Recovered;
    }

    public Integer getNoOfCountries() {
        return noOfCountries;
    }

    public void setDate(LocalDate date) {
        this.date = date;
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

    public void setDeaths100Cases(Double deaths100Cases) {
        this.deaths100Cases = deaths100Cases;
    }

    public void setRecovered100Cases(Double recovered100Cases) {
        this.recovered100Cases = recovered100Cases;
    }

    public void setDeaths100Recovered(Double deaths100Recovered) {
        this.deaths100Recovered = deaths100Recovered;
    }

    public void setNoOfCountries(Integer noOfCountries) {
        this.noOfCountries = noOfCountries;
    }
}
