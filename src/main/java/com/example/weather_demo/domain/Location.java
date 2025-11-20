package com.example.weather_demo.domain;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String country;

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MeteoData> meteoData = new ArrayList<>();

    public Location() {}

    public Location(String city, String country) {
        this.city = city;
        this.country = country;
    }

    public Long getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public List<MeteoData> getMeteoData() {
        return meteoData;
    }

    public void addMeteoData(MeteoData data) {
        meteoData.add(data);
        data.setLocation(this);
    }

    public void removeMeteoData(MeteoData data) {
        meteoData.remove(data);
        data.setLocation(null);
    }
}
