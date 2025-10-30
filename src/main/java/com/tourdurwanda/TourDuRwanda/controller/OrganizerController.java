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

import com.tourdurwanda.TourDuRwanda.model.Organizer;
import com.tourdurwanda.TourDuRwanda.service.OrganizerService;

@RestController
@RequestMapping("/api/organizers")
public class OrganizerController {

    @Autowired
    private OrganizerService organizerService;

    @PostMapping
    public ResponseEntity<String> createOrganizer(@RequestBody Organizer organizer) {
        String message = organizerService.createOrganizer(organizer);
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public ResponseEntity<List<Organizer>> getAllOrganizers() {
        List<Organizer> organizers = organizerService.getAllOrganizers();
        return ResponseEntity.ok(organizers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrganizerById(@PathVariable UUID id) {
        Optional<Organizer> organizer = organizerService.getOrganizerById(id);
        if (organizer.isPresent()) {
            return ResponseEntity.ok(organizer.get());
        } else {
            return ResponseEntity.status(404).body("Organizer not found.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateOrganizer(@PathVariable UUID id, @RequestBody Organizer updatedOrganizer) {
        String message = organizerService.updateOrganizer(id, updatedOrganizer);
        if (message.equals("Organizer not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrganizer(@PathVariable UUID id) {
        String message = organizerService.deleteOrganizer(id);
        if (message.equals("Organizer not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }
}