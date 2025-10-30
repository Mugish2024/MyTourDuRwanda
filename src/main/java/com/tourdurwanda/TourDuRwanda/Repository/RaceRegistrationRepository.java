package com.tourdurwanda.TourDuRwanda.Repository;


import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tourdurwanda.TourDuRwanda.model.RaceRegistration;

public interface RaceRegistrationRepository extends JpaRepository<RaceRegistration, UUID> {
    boolean existsByCyclistIdAndRaceId(UUID cyclistId, UUID raceId);
}
