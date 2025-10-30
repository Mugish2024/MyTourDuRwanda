package com.tourdurwanda.TourDuRwanda.service;



import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.CyclistStatsRepository;
import com.tourdurwanda.TourDuRwanda.model.CyclistStats;

@Service
public class CyclistStatsService {

    @Autowired
    private CyclistStatsRepository cyclistStatsRepository;

    public String createCyclistStats(CyclistStats cyclistStats) {
        if (cyclistStatsRepository.existsByCyclistId(cyclistStats.getCyclist().getId())) {
            return "Cyclist stats already exist.";
        }
        cyclistStatsRepository.save(cyclistStats);
        return "Cyclist stats saved successfully.";
    }

    public List<CyclistStats> getAllCyclistStats() {
        return cyclistStatsRepository.findAll();
    }

    public Optional<CyclistStats> getCyclistStatsById(UUID id) {
        return cyclistStatsRepository.findById(id);
    }

    public String updateCyclistStats(UUID id, CyclistStats updatedCyclistStats) {
        Optional<CyclistStats> existingCyclistStats = cyclistStatsRepository.findById(id);
        if (existingCyclistStats.isPresent()) {
            CyclistStats cyclistStats = existingCyclistStats.get();
            cyclistStats.setAverageSpeed(updatedCyclistStats.getAverageSpeed());
            cyclistStats.setTotalDistance(updatedCyclistStats.getTotalDistance());
            cyclistStats.setRanking(updatedCyclistStats.getRanking());
            cyclistStats.setCyclist(updatedCyclistStats.getCyclist());
            cyclistStatsRepository.save(cyclistStats);
            return "Cyclist stats updated successfully.";
        } else {
            return "Cyclist stats not found.";
        }
    }

    public String deleteCyclistStats(UUID id) {
        if (cyclistStatsRepository.existsById(id)) {
            cyclistStatsRepository.deleteById(id);
            return "Cyclist stats deleted successfully.";
        } else {
            return "Cyclist stats not found.";
        }
    }
}