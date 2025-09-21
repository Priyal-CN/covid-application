package com.example.covidApplication.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "staging_covid_timeseries")
public class CovidTimeseries {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "province_state")
    private String provinceState;

    @Column(name = "country_region")
    private String countryRegion;

    @Column(name = "lat")
    private Double lat;

    @Column(name = "long_double")
    private Double longDouble;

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

    @Column(name = "who_region")
    private String whoRegion;

    // Getters and Setters (or use Lombok @Data to generate them)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProvinceState() { return provinceState; }
    public void setProvinceState(String provinceState) { this.provinceState = provinceState; }

    public String getCountryRegion() { return countryRegion; }
    public void setCountryRegion(String countryRegion) { this.countryRegion = countryRegion; }

    public Double getLat() { return lat; }
    public void setLat(Double lat) { this.lat = lat; }

    public Double getLongDouble() { return longDouble; }
    public void setLongDouble(Double longDouble) { this.longDouble = longDouble; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Long getConfirmed() { return confirmed; }
    public void setConfirmed(Long confirmed) { this.confirmed = confirmed; }

    public Long getDeaths() { return deaths; }
    public void setDeaths(Long deaths) { this.deaths = deaths; }

    public Long getRecovered() { return recovered; }
    public void setRecovered(Long recovered) { this.recovered = recovered; }

    public Long getActive() { return active; }
    public void setActive(Long active) { this.active = active; }

    public String getWhoRegion() { return whoRegion; }
    public void setWhoRegion(String whoRegion) { this.whoRegion = whoRegion; }
}
