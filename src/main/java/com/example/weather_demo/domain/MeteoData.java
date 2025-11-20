package com.example.weather_demo.domain;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class MeteoData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date date;

    private Double temperature;
    private String description;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public MeteoData() {}

    public MeteoData(Date date, Double temperature, String description) {
        this.date = date;
        this.temperature = temperature;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
