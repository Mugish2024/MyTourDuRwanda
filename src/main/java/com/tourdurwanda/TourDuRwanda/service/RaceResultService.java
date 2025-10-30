package com.tourdurwanda.TourDuRwanda.service;



import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.RaceResultRepository;
import com.tourdurwanda.TourDuRwanda.model.RaceResult;

@Service
public class RaceResultService {

    @Autowired
    private RaceResultRepository raceResultRepository;

    public String createRaceResult(RaceResult raceResult) {
        if (raceResultRepository.existsByCyclistIdAndStageId(
            raceResult.getCyclist().getId(),
            raceResult.getStage().getId()
        )) {
            return "Race result already exists.";
        }
        raceResultRepository.save(raceResult);
        return "Race result saved successfully.";
    }

    public List<RaceResult> getAllRaceResults() {
        return raceResultRepository.findAll();
    }

    public Optional<RaceResult> getRaceResultById(UUID id) {
        return raceResultRepository.findById(id);
    }

    public String updateRaceResult(UUID id, RaceResult updatedRaceResult) {
        Optional<RaceResult> existingRaceResult = raceResultRepository.findById(id);
        if (existingRaceResult.isPresent()) {
            RaceResult raceResult = existingRaceResult.get();
            raceResult.setCyclist(updatedRaceResult.getCyclist());
            raceResult.setStage(updatedRaceResult.getStage());
            raceResult.setFinishTime(updatedRaceResult.getFinishTime());
            raceResult.setPosition(updatedRaceResult.getPosition());
            raceResultRepository.save(raceResult);
            return "Race result updated successfully.";
        } else {
            return "Race result not found.";
        }
    }

    public String deleteRaceResult(UUID id) {
        if (raceResultRepository.existsById(id)) {
            raceResultRepository.deleteById(id);
            return "Race result deleted successfully.";
        } else {
            return "Race result not found.";
        }
    }
}