package com.tourdurwanda.TourDuRwanda.Repository;



import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tourdurwanda.TourDuRwanda.model.Sponsor;

public interface SponsorRepository extends JpaRepository<Sponsor, UUID> {
    boolean existsByName(String name);
}