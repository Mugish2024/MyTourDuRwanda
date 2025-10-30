package com.tourdurwanda.TourDuRwanda.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendVerificationEmail(String to, String token) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Verify your email address");
        message.setText("Please click the following link to verify your email address:\n\n" +
                "http://localhost:8081/api/auth/verify-email?token=" + token + "\n\n" +
                "This link will expire in 24 hours.");
        
        mailSender.send(message);
    }
} 