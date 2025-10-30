package com.tourdurwanda.TourDuRwanda.Repository;





import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tourdurwanda.TourDuRwanda.model.Team;

public interface TeamRepository extends JpaRepository<Team, UUID> {
    boolean existsByName(String name);
}