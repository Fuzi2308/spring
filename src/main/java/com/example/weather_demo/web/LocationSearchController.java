package com.example.weather_demo.web;

import com.example.weather_demo.domain.Location;
import com.example.weather_demo.repository.LocationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/custom")
public class LocationSearchController {

    private final LocationRepository locationRepository;

    public LocationSearchController(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @GetMapping("/locations/by-country")
    public Page<Location> byCountry(@RequestParam String country,
                                    @RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "5") int size) {
        return locationRepository.findByCountryIgnoreCase(country, PageRequest.of(page, size));
    }

    @GetMapping("/locations/by-city")
    public Location byCity(@RequestParam String city) {
        return locationRepository.findByCityIgnoreCase(city)
                .orElse(null);
    }
}
