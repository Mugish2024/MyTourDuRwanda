package com.tourdurwanda.TourDuRwanda.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.RaceRepository;
import com.tourdurwanda.TourDuRwanda.model.Race;

@Service
public class RaceService {

    @Autowired
    private RaceRepository raceRepository;

    public String createRace(Race race) {
        if (raceRepository.existsByName(race.getName())) {
            return "Race already exists.";
        }
        raceRepository.save(race);
        return "Race saved successfully.";
    }

    public List<Race> getAllRaces() {
        return raceRepository.findAll();
    }

    public Optional<Race> getRaceById(UUID id) {
        return raceRepository.findById(id);
    }

    public String updateRace(UUID id, Race updatedRace) {
        Optional<Race> existingRace = raceRepository.findById(id);
        if (existingRace.isPresent()) {
            Race race = existingRace.get();
            race.setName(updatedRace.getName());
            race.setStartDate(updatedRace.getStartDate());
            race.setEndDate(updatedRace.getEndDate());
            race.setOrganizer(updatedRace.getOrganizer());
            raceRepository.save(race);
            return "Race updated successfully.";
        } else {
            return "Race not found.";
        }
    }

    public String deleteRace(UUID id) {
        if (raceRepository.existsById(id)) {
            raceRepository.deleteById(id);
            return "Race deleted successfully.";
        } else {
            return "Race not found.";
        }
    }
}