package com.tourdurwanda.TourDuRwanda.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.CyclistRepository;
import com.tourdurwanda.TourDuRwanda.Repository.UserRepository;
import com.tourdurwanda.TourDuRwanda.exception.CyclistException;
import com.tourdurwanda.TourDuRwanda.model.Cyclist;
import com.tourdurwanda.TourDuRwanda.model.User;

@Service
public class CyclistService {
    private static final Logger logger = LoggerFactory.getLogger(CyclistService.class);

    @Autowired
    private CyclistRepository cyclistRepository;

    @Autowired
    private UserRepository userRepository;

    public String createCyclist(Cyclist cyclist) {
        // Check if cyclist already exists
        if (cyclistRepository.existsByFirstNameAndLastName(cyclist.getFirstName(), cyclist.getLastName())) {
            logger.warn("Cyclist already exists: firstName={}, lastName={}", 
                       cyclist.getFirstName(), cyclist.getLastName());
            throw new CyclistException("Cyclist already exists.");
        }

        // Ensure the User exists
        User user = cyclist.getUser();
        if (user != null && user.getUsername() != null) {
            Optional<User> existingUser = userRepository.findByUsername(user.getUsername());
            if (existingUser.isPresent()) {
                cyclist.setUser(existingUser.get());
                logger.debug("Using existing user: username={}", user.getUsername());
            } else {
                logger.error("User not found: username={}", user.getUsername());
                throw new CyclistException("User does not exist: " + user.getUsername());
            }
        } else {
            logger.error("Cyclist creation failed: No valid user provided");
            throw new CyclistException("Cyclist must have a valid User.");
        }

        try {
            cyclistRepository.save(cyclist);
            logger.info("Cyclist created successfully: firstName={}, lastName={}", 
                       cyclist.getFirstName(), cyclist.getLastName());
            return "Cyclist saved successfully.";
        } catch (Exception e) {
            logger.error("Error saving cyclist: {}", e.getMessage(), e);
            throw new CyclistException("Error saving cyclist", e);
        }
    }

    public List<Cyclist> getAllCyclists() {
        logger.debug("Fetching all cyclists");
        return cyclistRepository.findAll();
    }

    public Optional<Cyclist> getCyclistById(UUID id) {
        logger.debug("Fetching cyclist by id: {}", id);
        return cyclistRepository.findById(id);
    }

    public Cyclist getCyclistByUsername(String username) {
        logger.debug("Fetching cyclist by username: {}", username);
        return cyclistRepository.findByUserUsername(username)
                .orElse(null);
    }

    public String updateCyclist(UUID id, Cyclist updatedCyclist) {
        Optional<Cyclist> existingCyclist = cyclistRepository.findById(id);
        if (existingCyclist.isPresent()) {
            Cyclist cyclist = existingCyclist.get();
            cyclist.setFirstName(updatedCyclist.getFirstName());
            cyclist.setLastName(updatedCyclist.getLastName());
            cyclist.setNationality(updatedCyclist.getNationality());
            cyclist.setTeam(updatedCyclist.getTeam());
            cyclistRepository.save(cyclist);
            return "Cyclist updated successfully.";
        } else {
            return "Cyclist not found.";
        }
    }

    public String deleteCyclist(UUID id) {
        if (cyclistRepository.existsById(id)) {
            cyclistRepository.deleteById(id);
            return "Cyclist deleted successfully.";
        } else {
            return "Cyclist not found.";
        }
    }
}