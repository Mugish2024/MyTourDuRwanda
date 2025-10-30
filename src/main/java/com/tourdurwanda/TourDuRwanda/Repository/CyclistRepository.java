package com.tourdurwanda.TourDuRwanda.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tourdurwanda.TourDuRwanda.model.Cyclist;

public interface CyclistRepository extends JpaRepository<Cyclist, UUID> {
    boolean existsByFirstNameAndLastName(String firstName, String lastName);
    Optional<Cyclist> findByUserUsername(String username);
}