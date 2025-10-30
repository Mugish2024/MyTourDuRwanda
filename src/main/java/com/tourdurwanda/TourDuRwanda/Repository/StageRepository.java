package com.tourdurwanda.TourDuRwanda.Repository;



import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tourdurwanda.TourDuRwanda.model.Stage;

public interface StageRepository extends JpaRepository<Stage, UUID> {
    boolean existsByName(String name);
}