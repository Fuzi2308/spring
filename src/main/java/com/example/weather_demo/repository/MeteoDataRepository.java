package com.example.weather_demo.repository;

import com.example.weather_demo.domain.Location;
import com.example.weather_demo.domain.MeteoData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.query.Param;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@RepositoryRestResource(path = "meteo", collectionResourceRel = "meteo")
public interface MeteoDataRepository extends JpaRepository<MeteoData, Long> {

    Page<MeteoData> findByDateGreaterThanEqualAndLocation(
            @Param("date") @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
            @Param("location") Location location,
            Pageable pageable
    );
}
