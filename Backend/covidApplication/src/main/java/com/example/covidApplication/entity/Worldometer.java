package com.example.covidApplication.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "staging_worldometer")
public class Worldometer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "country_region")
    private String countryRegion;

    private String continent;
    private Long population;
    private Long totalcases;
    private Long newcases;
    private Long totaldeaths;
    private Long newdeaths;
    private Long totalrecovered;
    private Long newrecovered;
    private Long activecases;
    private Integer serious_critical;
    private Double tot_cases_1m_pop;
    private Double deaths_1m_pop;
    private Long totaltests;
    private Double tests_1m_pop;

    @Column(name = "who_region")
    private String whoRegion;

    // Getters and Setters


    public Long getId() {
        return id;
    }

    public String getCountryRegion() {
        return countryRegion;
    }

    public String getContinent() {
        return continent;
    }

    public Long getPopulation() {
        return population;
    }

    public Long getTotalcases() {
        return totalcases;
    }

    public Long getNewcases() {
        return newcases;
    }

    public Long getTotaldeaths() {
        return totaldeaths;
    }

    public Long getNewdeaths() {
        return newdeaths;
    }

    public Long getTotalrecovered() {
        return totalrecovered;
    }

    public Long getNewrecovered() {
        return newrecovered;
    }

    public Long getActivecases() {
        return activecases;
    }

    public Integer getSerious_critical() {
        return serious_critical;
    }

    public Double getTot_cases_1m_pop() {
        return tot_cases_1m_pop;
    }

    public Double getDeaths_1m_pop() {
        return deaths_1m_pop;
    }

    public Long getTotaltests() {
        return totaltests;
    }

    public Double getTests_1m_pop() {
        return tests_1m_pop;
    }

    public String getWhoRegion() {
        return whoRegion;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCountryRegion(String countryRegion) {
        this.countryRegion = countryRegion;
    }

    public void setContinent(String continent) {
        this.continent = continent;
    }

    public void setPopulation(Long population) {
        this.population = population;
    }

    public void setTotalcases(Long totalcases) {
        this.totalcases = totalcases;
    }

    public void setNewcases(Long newcases) {
        this.newcases = newcases;
    }

    public void setTotaldeaths(Long totaldeaths) {
        this.totaldeaths = totaldeaths;
    }

    public void setNewdeaths(Long newdeaths) {
        this.newdeaths = newdeaths;
    }

    public void setTotalrecovered(Long totalrecovered) {
        this.totalrecovered = totalrecovered;
    }

    public void setNewrecovered(Long newrecovered) {
        this.newrecovered = newrecovered;
    }

    public void setActivecases(Long activecases) {
        this.activecases = activecases;
    }

    public void setSerious_critical(Integer serious_critical) {
        this.serious_critical = serious_critical;
    }

    public void setTot_cases_1m_pop(Double tot_cases_1m_pop) {
        this.tot_cases_1m_pop = tot_cases_1m_pop;
    }

    public void setDeaths_1m_pop(Double deaths_1m_pop) {
        this.deaths_1m_pop = deaths_1m_pop;
    }

    public void setTotaltests(Long totaltests) {
        this.totaltests = totaltests;
    }

    public void setTests_1m_pop(Double tests_1m_pop) {
        this.tests_1m_pop = tests_1m_pop;
    }

    public void setWhoRegion(String whoRegion) {
        this.whoRegion = whoRegion;
    }
}
