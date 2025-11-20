package com.example.weather_demo.repository;

import com.example.weather_demo.domain.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

@RepositoryRestResource(path = "locations", collectionResourceRel = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {

    Page<Location> findByCountryIgnoreCase(@Param("country") String country, Pageable pageable);

    Optional<Location> findByCityIgnoreCase(@Param("city") String city);
}
