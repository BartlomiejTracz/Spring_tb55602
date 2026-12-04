package com.example.demo.repository;

import com.example.demo.model.Location;
import com.example.demo.model.Weather;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@RepositoryRestResource
public interface WeatherRepository extends JpaRepository<Weather, Long> {
    Page<Weather> findByDateGreaterThanEqualAndLocation(
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            Location location,
            Pageable pageable
    );
}