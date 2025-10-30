package com.tourdurwanda.TourDuRwanda.Repository;



import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tourdurwanda.TourDuRwanda.model.CyclistStats;

public interface CyclistStatsRepository extends JpaRepository<CyclistStats, UUID> {
    boolean existsByCyclistId(UUID cyclistId);
}