package com.tourdurwanda.TourDuRwanda.Repository;



import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tourdurwanda.TourDuRwanda.model.Organizer;

public interface OrganizerRepository extends JpaRepository<Organizer, UUID> {
    boolean existsByName(String name);
}