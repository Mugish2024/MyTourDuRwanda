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

import com.tourdurwanda.TourDuRwanda.model.CyclistStats;
import com.tourdurwanda.TourDuRwanda.service.CyclistStatsService;

@RestController
@RequestMapping("/api/cyclist-stats")
public class CyclistStatsController {

    @Autowired
    private CyclistStatsService cyclistStatsService;

    @PostMapping
    public ResponseEntity<String> createCyclistStats(@RequestBody CyclistStats cyclistStats) {
        String message = cyclistStatsService.createCyclistStats(cyclistStats);
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public ResponseEntity<List<CyclistStats>> getAllCyclistStats() {
        List<CyclistStats> stats = cyclistStatsService.getAllCyclistStats();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCyclistStatsById(@PathVariable UUID id) {
        Optional<CyclistStats> stats = cyclistStatsService.getCyclistStatsById(id);
        if (stats.isPresent()) {
            return ResponseEntity.ok(stats.get());
        } else {
            return ResponseEntity.status(404).body("Cyclist stats not found.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCyclistStats(@PathVariable UUID id, @RequestBody CyclistStats updatedCyclistStats) {
        String message = cyclistStatsService.updateCyclistStats(id, updatedCyclistStats);
        if (message.equals("Cyclist stats not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCyclistStats(@PathVariable UUID id) {
        String message = cyclistStatsService.deleteCyclistStats(id);
        if (message.equals("Cyclist stats not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }
}