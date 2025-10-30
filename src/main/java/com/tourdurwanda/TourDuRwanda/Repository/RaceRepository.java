package com.tourdurwanda.TourDuRwanda.Repository;


import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tourdurwanda.TourDuRwanda.model.Race;

public interface RaceRepository extends JpaRepository<Race, UUID> {
    boolean existsByName(String name);
}