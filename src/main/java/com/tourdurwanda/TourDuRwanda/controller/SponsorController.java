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

import com.tourdurwanda.TourDuRwanda.model.Sponsor;
import com.tourdurwanda.TourDuRwanda.service.SponsorService;

@RestController
@RequestMapping("/api/sponsors")
public class SponsorController {

    @Autowired
    private SponsorService sponsorService;

    @PostMapping
    public ResponseEntity<String> createSponsor(@RequestBody Sponsor sponsor) {
        String message = sponsorService.createSponsor(sponsor);
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public ResponseEntity<List<Sponsor>> getAllSponsors() {
        List<Sponsor> sponsors = sponsorService.getAllSponsors();
        return ResponseEntity.ok(sponsors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSponsorById(@PathVariable UUID id) {
        Optional<Sponsor> sponsor = sponsorService.getSponsorById(id);
        if (sponsor.isPresent()) {
            return ResponseEntity.ok(sponsor.get());
        } else {
            return ResponseEntity.status(404).body("Sponsor not found.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateSponsor(@PathVariable UUID id, @RequestBody Sponsor updatedSponsor) {
        String message = sponsorService.updateSponsor(id, updatedSponsor);
        if (message.equals("Sponsor not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSponsor(@PathVariable UUID id) {
        String message = sponsorService.deleteSponsor(id);
        if (message.equals("Sponsor not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }
}