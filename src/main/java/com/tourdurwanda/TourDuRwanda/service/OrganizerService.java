package com.tourdurwanda.TourDuRwanda.service;



import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.OrganizerRepository;
import com.tourdurwanda.TourDuRwanda.model.Organizer;

@Service
public class OrganizerService {

    @Autowired
    private OrganizerRepository organizerRepository;

    public String createOrganizer(Organizer organizer) {
        if (organizerRepository.existsByName(organizer.getName())) {
            return "Organizer already exists.";
        }
        organizerRepository.save(organizer);
        return "Organizer saved successfully.";
    }

    public List<Organizer> getAllOrganizers() {
        return organizerRepository.findAll();
    }

    public Optional<Organizer> getOrganizerById(UUID id) {
        return organizerRepository.findById(id);
    }

    public String updateOrganizer(UUID id, Organizer updatedOrganizer) {
        Optional<Organizer> existingOrganizer = organizerRepository.findById(id);
        if (existingOrganizer.isPresent()) {
            Organizer organizer = existingOrganizer.get();
            organizer.setName(updatedOrganizer.getName());
            organizer.setContact(updatedOrganizer.getContact());
            organizerRepository.save(organizer);
            return "Organizer updated successfully.";
        } else {
            return "Organizer not found.";
        }
    }

    public String deleteOrganizer(UUID id) {
        if (organizerRepository.existsById(id)) {
            organizerRepository.deleteById(id);
            return "Organizer deleted successfully.";
        } else {
            return "Organizer not found.";
        }
    }
}