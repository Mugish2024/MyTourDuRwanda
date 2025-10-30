package com.tourdurwanda.TourDuRwanda.service;



import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.RaceRegistrationRepository;
import com.tourdurwanda.TourDuRwanda.model.RaceRegistration;

@Service
public class RaceRegistrationService {

    @Autowired
    private RaceRegistrationRepository raceRegistrationRepository;

    public String createRaceRegistration(RaceRegistration raceRegistration) {
        if (raceRegistrationRepository.existsByCyclistIdAndRaceId(
            raceRegistration.getCyclist().getId(),
            raceRegistration.getRace().getId()
        )) {
            return "Race registration already exists.";
        }
        raceRegistrationRepository.save(raceRegistration);
        return "Race registration saved successfully.";
    }

    public List<RaceRegistration> getAllRaceRegistrations() {
        return raceRegistrationRepository.findAll();
    }

    public Optional<RaceRegistration> getRaceRegistrationById(UUID id) {
        return raceRegistrationRepository.findById(id);
    }

    public String updateRaceRegistration(UUID id, RaceRegistration updatedRaceRegistration) {
        Optional<RaceRegistration> existingRaceRegistration = raceRegistrationRepository.findById(id);
        if (existingRaceRegistration.isPresent()) {
            RaceRegistration raceRegistration = existingRaceRegistration.get();
            raceRegistration.setCyclist(updatedRaceRegistration.getCyclist());
            raceRegistration.setRace(updatedRaceRegistration.getRace());
            raceRegistration.setRegistrationDate(updatedRaceRegistration.getRegistrationDate());
            raceRegistrationRepository.save(raceRegistration);
            return "Race registration updated successfully.";
        } else {
            return "Race registration not found.";
        }
    }

    public String deleteRaceRegistration(UUID id) {
        if (raceRegistrationRepository.existsById(id)) {
            raceRegistrationRepository.deleteById(id);
            return "Race registration deleted successfully.";
        } else {
            return "Race registration not found.";
        }
    }
}