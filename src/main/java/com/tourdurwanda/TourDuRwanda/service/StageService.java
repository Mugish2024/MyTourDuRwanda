package com.tourdurwanda.TourDuRwanda.service;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.StageRepository;
import com.tourdurwanda.TourDuRwanda.model.Stage;

@Service
public class StageService {

    @Autowired
    private StageRepository stageRepository;

    public String createStage(Stage stage) {
        if (stageRepository.existsByName(stage.getName())) {
            return "Stage already exists.";
        }
        stageRepository.save(stage);
        return "Stage saved successfully.";
    }

    public List<Stage> getAllStages() {
        return stageRepository.findAll();
    }

    public Optional<Stage> getStageById(UUID id) {
        return stageRepository.findById(id);
    }

    public String updateStage(UUID id, Stage updatedStage) {
        Optional<Stage> existingStage = stageRepository.findById(id);
        if (existingStage.isPresent()) {
            Stage stage = existingStage.get();
            stage.setName(updatedStage.getName());
            stage.setDistance(updatedStage.getDistance());
            stage.setElevationGain(updatedStage.getElevationGain());
            stage.setRace(updatedStage.getRace());
            stageRepository.save(stage);
            return "Stage updated successfully.";
        } else {
            return "Stage not found.";
        }
    }

    public String deleteStage(UUID id) {
        if (stageRepository.existsById(id)) {
            stageRepository.deleteById(id);
            return "Stage deleted successfully.";
        } else {
            return "Stage not found.";
        }
    }
}
