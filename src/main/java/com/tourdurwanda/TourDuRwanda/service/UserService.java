package com.tourdurwanda.TourDuRwanda.service;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tourdurwanda.TourDuRwanda.Repository.EmailVerificationTokenRepository;
import com.tourdurwanda.TourDuRwanda.model.EmailVerificationToken;
import com.tourdurwanda.TourDuRwanda.model.User;
import com.tourdurwanda.TourDuRwanda.Repository.UserRepository;

@Service
public class UserService implements UserDetailsService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Autowired
    private EmailVerificationTokenRepository tokenRepository;

    public String registerUser(User user) {
        logger.debug("Registering user: email={}, role={}", user.getEmail(), user.getRole());
        
        try {
            // Check if email exists
            if (userRepository.existsByEmail(user.getEmail())) {
                logger.warn("Email already exists: {}", user.getEmail());
                return "Email already exists.";
            }
           
            String encodedPassword = passwordEncoder.encode(user.getPassword());
            user.setPassword(encodedPassword);
            user.setEmailVerified(false);
            user.setEnabled(false); // Set user as disabled until email verification
            
            User savedUser = userRepository.save(user);
            
            // Create and save verification token
            String token = UUID.randomUUID().toString();
            EmailVerificationToken verificationToken = new EmailVerificationToken(token, savedUser);
            tokenRepository.save(verificationToken);
            
            // Send verification email
            emailService.sendVerificationEmail(savedUser.getEmail(), token);
            
            logger.info("User registered successfully: email={}, id={}, role={}", 
                       savedUser.getEmail(), savedUser.getId(), savedUser.getRole());
            return "Registration successful. Please check your email to verify your account before logging in.";
        } catch (DataIntegrityViolationException e) {
            logger.error("Database constraint violation: {}", e.getMessage());
            return "Email already exists.";
        } catch (Exception e) {
            logger.error("Error saving user: email={}, error={}", user.getEmail(), e.getMessage());
            throw e;
        }
    }

    public String verifyEmail(String token) {
        Optional<EmailVerificationToken> verificationToken = tokenRepository.findByToken(token);
        
        if (verificationToken.isEmpty()) {
            return "Invalid verification token.";
        }
        
        EmailVerificationToken tokenEntity = verificationToken.get();
        
        if (tokenEntity.isExpired()) {
            return "Verification token has expired.";
        }
        
        if (tokenEntity.isVerified()) {
            return "Email already verified.";
        }
        
        User user = tokenEntity.getUser();
        user.setEmailVerified(true);
        user.setEnabled(true); // Enable the user after email verification
        userRepository.save(user);
        
        tokenEntity.setVerified(true);
        tokenRepository.save(tokenEntity);
        
        return "Email verified successfully. You can now log in.";
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        logger.debug("Loading user by email: {}", email);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    logger.error("User not found: email={}", email);
                    return new UsernameNotFoundException("User not found: " + email);
                });
        
        logger.debug("Found user: email={}, role={}", user.getEmail(), user.getRole());
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                new ArrayList<>()
        );
    }

    public void deleteAllUsers() {
        logger.info("Deleting all users and their verification tokens");
        // First delete all verification tokens to avoid foreign key constraint issues
        tokenRepository.deleteAll();
        // Then delete all users
        userRepository.deleteAll();
        logger.info("All users and verification tokens deleted successfully");
    }
}