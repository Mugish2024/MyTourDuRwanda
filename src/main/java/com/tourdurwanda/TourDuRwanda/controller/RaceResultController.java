package com.tourdurwanda.TourDuRwanda.controller;



import com.tourdurwanda.TourDuRwanda.model.RaceResult;
import com.tourdurwanda.TourDuRwanda.service.RaceResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/race-results")
public class RaceResultController {

    @Autowired
    private RaceResultService raceResultService;

    @PostMapping
    public ResponseEntity<String> createRaceResult(@RequestBody RaceResult raceResult) {
        String message = raceResultService.createRaceResult(raceResult);
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public ResponseEntity<List<RaceResult>> getAllRaceResults() {
        List<RaceResult> results = raceResultService.getAllRaceResults();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRaceResultById(@PathVariable UUID id) {
        Optional<RaceResult> result = raceResultService.getRaceResultById(id);
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        } else {
            return ResponseEntity.status(404).body("Race result not found.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateRaceResult(@PathVariable UUID id, @RequestBody RaceResult updatedRaceResult) {
        String message = raceResultService.updateRaceResult(id, updatedRaceResult);
        if (message.equals("Race result not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRaceResult(@PathVariable UUID id) {
        String message = raceResultService.deleteRaceResult(id);
        if (message.equals("Race result not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }
}