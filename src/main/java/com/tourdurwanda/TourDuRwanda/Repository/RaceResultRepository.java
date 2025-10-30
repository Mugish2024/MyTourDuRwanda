package com.tourdurwanda.TourDuRwanda.Repository;



import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tourdurwanda.TourDuRwanda.model.RaceResult;

public interface RaceResultRepository extends JpaRepository<RaceResult, UUID> {
    boolean existsByCyclistIdAndStageId(UUID cyclistId, UUID stageId);
}