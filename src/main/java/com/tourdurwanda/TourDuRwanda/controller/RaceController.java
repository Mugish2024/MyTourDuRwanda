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

import com.tourdurwanda.TourDuRwanda.model.Race;
import com.tourdurwanda.TourDuRwanda.service.RaceService;

@RestController
@RequestMapping("/api/races")
public class RaceController {

    @Autowired
    private RaceService raceService;

    @PostMapping
    public ResponseEntity<String> createRace(@RequestBody Race race) {
        String message = raceService.createRace(race);
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public ResponseEntity<List<Race>> getAllRaces() {
        List<Race> races = raceService.getAllRaces();
        return ResponseEntity.ok(races);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRaceById(@PathVariable UUID id) {
        Optional<Race> race = raceService.getRaceById(id);
        if (race.isPresent()) {
            return ResponseEntity.ok(race.get());
        } else {
            return ResponseEntity.status(404).body("Race not found.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateRace(@PathVariable UUID id, @RequestBody Race updatedRace) {
        String message = raceService.updateRace(id, updatedRace);
        if (message.equals("Race not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRace(@PathVariable UUID id) {
        String message = raceService.deleteRace(id);
        if (message.equals("Race not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }
}