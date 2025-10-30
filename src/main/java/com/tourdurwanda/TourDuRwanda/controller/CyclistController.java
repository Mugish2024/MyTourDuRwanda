package com.tourdurwanda.TourDuRwanda.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tourdurwanda.TourDuRwanda.model.Cyclist;
import com.tourdurwanda.TourDuRwanda.model.User; // Ensure this import is present
import com.tourdurwanda.TourDuRwanda.Repository.UserRepository; // Add this import
import com.tourdurwanda.TourDuRwanda.service.CyclistService;

@RestController
@RequestMapping("/api/cyclists")
@CrossOrigin(origins = "http://localhost:3000")
public class CyclistController {

    @Autowired
    private CyclistService cyclistService;

    @Autowired
    private UserRepository userRepository; // Add this dependency

    @PostMapping
    public ResponseEntity<String> createCyclist(@RequestBody Cyclist cyclist, Authentication authentication) {
        // Check if the user is authenticated
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body("Unauthorized: Please log in.");
        }

        // Get the username from the authentication object
        String username = authentication.getName();

        // Fetch the User entity from the database
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));

        // Set the authenticated user on the Cyclist object
        cyclist.setUser(user);

        // Log the received cyclist for debugging
        System.out.println("Received cyclist: firstName=" + cyclist.getFirstName() + 
                           ", lastName=" + cyclist.getLastName() + 
                           ", user=" + (cyclist.getUser() != null ? 
                                        "id=" + cyclist.getUser().getId() + 
                                        ", username=" + cyclist.getUser().getUsername() : 
                                        "null"));

        // Create the cyclist via the service
        String message = cyclistService.createCyclist(cyclist);
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public ResponseEntity<List<Cyclist>> getAllCyclists() {
        List<Cyclist> cyclists = cyclistService.getAllCyclists();
        return ResponseEntity.ok(cyclists);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCyclistById(@PathVariable UUID id) {
        Optional<Cyclist> cyclist = cyclistService.getCyclistById(id);
        if (cyclist.isPresent()) {
            return ResponseEntity.ok(cyclist.get());
        } else {
            return ResponseEntity.status(404).body("Cyclist not found.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCyclist(@PathVariable UUID id, @RequestBody Cyclist updatedCyclist) {
        String message = cyclistService.updateCyclist(id, updatedCyclist);
        if (message.equals("Cyclist not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCyclist(@PathVariable UUID id) {
        String message = cyclistService.deleteCyclist(id);
        if (message.equals("Cyclist not found.")) {
            return ResponseEntity.status(404).body(message);
        }
        return ResponseEntity.ok(message);
    }

    private String extractUsernameFromToken(String token) {
        // Simplified for example; use JwtUtil in production
        return token.split(" ")[1]; // Replace with actual JWT parsing
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentCyclist(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body("Unauthorized: Please log in.");
        }

        String username;
        try {
            username = authentication.getName();
        } catch (Exception e) {
            return ResponseEntity.status(401).body("Invalid token.");
        }

        Cyclist cyclist = cyclistService.getCyclistByUsername(username);
        if (cyclist != null) {
            return ResponseEntity.ok(cyclist);
        } else {
            return ResponseEntity.ok(new ProfileResponse(username, null, "Please complete your cyclist profile."));
        }
    }

    public static class ProfileResponse {
        private String username;
        private Cyclist cyclist;
        private String message;

        public ProfileResponse(String username, Cyclist cyclist, String message) {
            this.username = username;
            this.cyclist = cyclist;
            this.message = message;
        }

        public String getUsername() { return username; }
        public Cyclist getCyclist() { return cyclist; }
        public String getMessage() { return message; }
    }
}