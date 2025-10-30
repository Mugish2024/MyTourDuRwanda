package com.tourdurwanda.TourDuRwanda.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.SponsorRepository;
import com.tourdurwanda.TourDuRwanda.model.Sponsor;

@Service
public class SponsorService {

    @Autowired
    private SponsorRepository sponsorRepository;

    public String createSponsor(Sponsor sponsor) {
        if (sponsorRepository.existsByName(sponsor.getName())) {
            return "Sponsor already exists.";
        }
        sponsorRepository.save(sponsor);
        return "Sponsor saved successfully.";
    }

    public List<Sponsor> getAllSponsors() {
        return sponsorRepository.findAll();
    }

    public Optional<Sponsor> getSponsorById(UUID id) {
        return sponsorRepository.findById(id);
    }

    public String updateSponsor(UUID id, Sponsor updatedSponsor) {
        Optional<Sponsor> existingSponsor = sponsorRepository.findById(id);
        if (existingSponsor.isPresent()) {
            Sponsor sponsor = existingSponsor.get();
            sponsor.setName(updatedSponsor.getName());
            sponsor.setIndustry(updatedSponsor.getIndustry());
            sponsorRepository.save(sponsor);
            return "Sponsor updated successfully.";
        } else {
            return "Sponsor not found.";
        }
    }

    public String deleteSponsor(UUID id) {
        if (sponsorRepository.existsById(id)) {
            sponsorRepository.deleteById(id);
            return "Sponsor deleted successfully.";
        } else {
            return "Sponsor not found.";
        }
    }
}