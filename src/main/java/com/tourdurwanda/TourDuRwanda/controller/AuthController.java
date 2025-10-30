package com.tourdurwanda.TourDuRwanda.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tourdurwanda.TourDuRwanda.config.JwtUtil;
import com.tourdurwanda.TourDuRwanda.model.User;
import com.tourdurwanda.TourDuRwanda.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        logger.debug("Login attempt: email={}", loginRequest.getEmail());
        try {
            // First check if user exists and email is verified
            User user = userService.findByEmail(loginRequest.getEmail())
                    .orElseThrow(() -> new UsernameNotFoundException("User not found: " + loginRequest.getEmail()));
            
            if (!user.isEmailVerified()) {
                logger.warn("Login failed: email={}, error=Email not verified", user.getEmail());
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new AuthResponse(null, null, "Please verify your email before logging in."));
            }

            if (!user.isEnabled()) {
                logger.warn("Login failed: email={}, error=Account disabled", user.getEmail());
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new AuthResponse(null, null, "Your account is not active. Please verify your email."));
            }

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
            );
            
            if (user.getRole() == null) {
                logger.error("Login failed: email={}, error=User role is null", user.getEmail());
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new AuthResponse(null, null, "Login failed: User role is null"));
            }
            
            String jwt = jwtUtil.generateToken(user.getEmail(), user.getRole().toString());
            logger.info("Login successful: email={}, role={}", user.getEmail(), user.getRole());
            return ResponseEntity.ok(new AuthResponse(jwt, user.getRole().toString(), "Login successful"));
        } catch (Exception e) {
            logger.error("Login failed: email={}, error={}", loginRequest.getEmail(), e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse(null, null, "Login failed: " + e.getMessage()));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        String result = userService.registerUser(user);
        return ResponseEntity.ok(new RegistrationResponse(result));
    }

    @GetMapping("/verify-email")
    public ResponseEntity<?> verifyEmail(@RequestParam String token) {
        String result = userService.verifyEmail(token);
        return ResponseEntity.ok(new RegistrationResponse(result));
    }

    @DeleteMapping("/delete-all-users")
    public ResponseEntity<?> deleteAllUsers() {
        try {
            userService.deleteAllUsers();
            return ResponseEntity.ok(new RegistrationResponse("All users deleted successfully"));
        } catch (Exception e) {
            logger.error("Error deleting users: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new RegistrationResponse("Error deleting users: " + e.getMessage()));
        }
    }

    static class AuthResponse {
        private String token;
        private String role;
        private String message;

        public AuthResponse(String token, String role, String message) {
            this.token = token;
            this.role = role;
            this.message = message;
        }

        public String getToken() {
            return token;
        }

        public String getRole() {
            return role;
        }

        public String getMessage() {
            return message;
        }
    }

    static class RegistrationResponse {
        private String message;

        public RegistrationResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }
}