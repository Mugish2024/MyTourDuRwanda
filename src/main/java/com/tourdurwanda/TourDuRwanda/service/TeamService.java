package com.tourdurwanda.TourDuRwanda.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.TeamRepository;
import com.tourdurwanda.TourDuRwanda.model.Team;

@Service
public class TeamService {

    @Autowired
    private TeamRepository teamRepository;

    public String createTeam(Team team) {
        if (teamRepository.existsByName(team.getName())) {
            return "Team already exists.";
        }
        teamRepository.save(team);
        return "Team saved successfully.";
    }

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public Optional<Team> getTeamById(UUID id) {
        return teamRepository.findById(id);
    }

    public String updateTeam(UUID id, Team updatedTeam) {
        Optional<Team> existingTeam = teamRepository.findById(id);
        if (existingTeam.isPresent()) {
            Team team = existingTeam.get();
            team.setName(updatedTeam.getName());
            team.setCountry(updatedTeam.getCountry());
            teamRepository.save(team);
            return "Team updated successfully.";
        } else {
            return "Team not found.";
        }
    }

    public String deleteTeam(UUID id) {
        if (teamRepository.existsById(id)) {
            teamRepository.deleteById(id);
            return "Team deleted successfully.";
        } else {
            return "Team not found.";
        }
    }
}