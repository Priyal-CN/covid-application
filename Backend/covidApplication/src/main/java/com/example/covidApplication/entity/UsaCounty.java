package com.example.covidApplication.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "staging_usa_county")
public class UsaCounty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;


    @Column(name = "uid")
    private Long uid;

    @Column(name = "iso2")
    private String iso2;

    @Column(name = "iso3")
    private String iso3;

    @Column(name = "code3")
    private Integer code3;

    @Column(name = "fips")
    private String fips;

    @Column(name = "admin2")
    private String admin2;

    @Column(name = "province_state")
    private String provinceState;

    @Column(name = "country_region")
    private String countryRegion;

    @Column(name = "lat")
    private Double lat;

    @Column(name = "long_double")
    private Double longDouble;

    @Column(name = "combined_key")
    private String combinedKey;

    @Column(name = "population")
    private Long population;

    @Column(name = "date")
    private Date date;

    @Column(name = "confirmed")
    private Integer confirmed;

    @Column(name = "deaths")
    private Integer deaths;

    @Column(name = "recovered")
    private Integer recovered;

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public Long getUid() {
        return uid;
    }

    public String getIso2() {
        return iso2;
    }

    public String getIso3() {
        return iso3;
    }

    public Integer getCode3() {
        return code3;
    }

    public String getFips() {
        return fips;
    }

    public String getAdmin2() {
        return admin2;
    }

    public String getProvinceState() {
        return provinceState;
    }

    public String getCountryRegion() {
        return countryRegion;
    }

    public Double getLat() {
        return lat;
    }

    public Double getLongDouble() {
        return longDouble;
    }

    public String getCombinedKey() {
        return combinedKey;
    }

    public Long getPopulation() {
        return population;
    }

    public Date getDate() {
        return date;
    }

    public Integer getConfirmed() {
        return confirmed;
    }

    public Integer getDeaths() {
        return deaths;
    }

    public Integer getRecovered() {
        return recovered;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUid(Long uid) {
        this.uid = uid;
    }

    public void setIso2(String iso2) {
        this.iso2 = iso2;
    }

    public void setIso3(String iso3) {
        this.iso3 = iso3;
    }

    public void setCode3(Integer code3) {
        this.code3 = code3;
    }

    public void setFips(String fips) {
        this.fips = fips;
    }

    public void setAdmin2(String admin2) {
        this.admin2 = admin2;
    }

    public void setProvinceState(String provinceState) {
        this.provinceState = provinceState;
    }

    public void setCountryRegion(String countryRegion) {
        this.countryRegion = countryRegion;
    }

    public void setLat(Double lat) {
        this.lat = lat;
    }

    public void setLongDouble(Double longDouble) {
        this.longDouble = longDouble;
    }

    public void setCombinedKey(String combinedKey) {
        this.combinedKey = combinedKey;
    }

    public void setPopulation(Long population) {
        this.population = population;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setConfirmed(Integer confirmed) {
        this.confirmed = confirmed;
    }

    public void setDeaths(Integer deaths) {
        this.deaths = deaths;
    }

    public void setRecovered(Integer recovered) {
        this.recovered = recovered;
    }
}
