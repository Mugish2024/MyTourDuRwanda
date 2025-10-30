package com.tourdurwanda.TourDuRwanda.controller;



import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tourdurwanda.TourDuRwanda.model.RaceRegistration;
import com.tourdurwanda.TourDuRwanda.service.RaceRegistrationService;

@RestController
@RequestMapping("/api/race-registrations")
public class RaceRegistrationController {

    @Autowired
    private RaceRegistrationService raceRegistrationService;

    @PostMapping
    public ResponseEntity<String> createRaceRegistration(@RequestBody RaceRegistration raceRegistration) {
        String message = raceRegistrationService.createRaceRegistration(raceRegistration);
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public ResponseEntity<List<RaceRegistration>> getAllRaceRegistrations() {
        List<RaceRegistration> registrations = raceRegistrationService.getAllRaceRegistrations();
        return ResponseEntity.ok(registrations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRaceRegistrationById(@PathVariable UUID id) {
        Optional<RaceRegistration> registration = raceRegistrationService.getRaceRegistrationById(id);
        if (registration.isPresent()) {
            return ResponseEntity.ok(registration.get());
        } else {
            return ResponseEntity.status(404).body("Race registration not found.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateRaceRegistration(@PathVariable UUID id, @RequestBody RaceRegistration updatedRaceRegistration) {
        String message = raceRegistrationService.updateRaceRegistration(id, updatedRaceRegistration);
        if (message.equals("Race registration not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRaceRegistration(@PathVariable UUID id) {
        String message = raceRegistrationService.deleteRaceRegistration(id);
        if (message.equals("Race registration not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }
}