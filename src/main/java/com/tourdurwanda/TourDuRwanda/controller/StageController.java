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

import com.tourdurwanda.TourDuRwanda.model.Stage;
import com.tourdurwanda.TourDuRwanda.service.StageService;

@RestController
@RequestMapping("/api/stages")
public class StageController {

    @Autowired
    private StageService stageService;

    @PostMapping
    public ResponseEntity<String> createStage(@RequestBody Stage stage) {
        String message = stageService.createStage(stage);
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public ResponseEntity<List<Stage>> getAllStages() {
        List<Stage> stages = stageService.getAllStages();
        return ResponseEntity.ok(stages);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStageById(@PathVariable UUID id) {
        Optional<Stage> stage = stageService.getStageById(id);
        if (stage.isPresent()) {
            return ResponseEntity.ok(stage.get());
        } else {
            return ResponseEntity.status(404).body("Stage not found.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStage(@PathVariable UUID id, @RequestBody Stage updatedStage) {
        String message = stageService.updateStage(id, updatedStage);
        if (message.equals("Stage not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStage(@PathVariable UUID id) {
        String message = stageService.deleteStage(id);
        if (message.equals("Stage not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }
}