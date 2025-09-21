package com.example.covidApplication.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "staging_country_latest")
public class CountryLatest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String country_region;
    private Long confirmed;
    private Long deaths;
    private Long recovered;
    private Long active;
    private Long new_cases;
    private Long new_deaths;
    private Long new_recovered;
    private Double deaths_100_cases;
    private Double recovered_100_cases;
    private Double deaths_100_recovered;
    private Long confirmed_last_week;
    private Long c_1_week_change;
    private Double c_1_week_pct_increase;
    private String who_region;

    // Getters and setters

    public Long getId() {
        return id;
    }

    public String getCountry_region() {
        return country_region;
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

    public Long getNew_cases() {
        return new_cases;
    }

    public Long getNew_deaths() {
        return new_deaths;
    }

    public Long getNew_recovered() {
        return new_recovered;
    }

    public Double getDeaths_100_cases() {
        return deaths_100_cases;
    }

    public Double getRecovered_100_cases() {
        return recovered_100_cases;
    }

    public Double getDeaths_100_recovered() {
        return deaths_100_recovered;
    }

    public Long getConfirmed_last_week() {
        return confirmed_last_week;
    }

    public Long getC_1_week_change() {
        return c_1_week_change;
    }

    public Double getC_1_week_pct_increase() {
        return c_1_week_pct_increase;
    }

    public String getWho_region() {
        return who_region;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCountry_region(String country_region) {
        this.country_region = country_region;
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

    public void setNew_cases(Long new_cases) {
        this.new_cases = new_cases;
    }

    public void setNew_deaths(Long new_deaths) {
        this.new_deaths = new_deaths;
    }

    public void setNew_recovered(Long new_recovered) {
        this.new_recovered = new_recovered;
    }

    public void setDeaths_100_cases(Double deaths_100_cases) {
        this.deaths_100_cases = deaths_100_cases;
    }

    public void setRecovered_100_cases(Double recovered_100_cases) {
        this.recovered_100_cases = recovered_100_cases;
    }

    public void setDeaths_100_recovered(Double deaths_100_recovered) {
        this.deaths_100_recovered = deaths_100_recovered;
    }

    public void setConfirmed_last_week(Long confirmed_last_week) {
        this.confirmed_last_week = confirmed_last_week;
    }

    public void setC_1_week_change(Long c_1_week_change) {
        this.c_1_week_change = c_1_week_change;
    }

    public void setC_1_week_pct_increase(Double c_1_week_pct_increase) {
        this.c_1_week_pct_increase = c_1_week_pct_increase;
    }

    public void setWho_region(String who_region) {
        this.who_region = who_region;
    }
}
