package com.jobportal.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String from;

    public void sendApplicationNotification(String to, String candidateName, String jobTitle) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(from);
            message.setTo(to);
            message.setSubject("New Job Application Received");
            message.setText("Hello,\n\nCandidate " + candidateName + " applied for: " + jobTitle + ".\n\nRegards,\nJob Portal");
            mailSender.send(message);
        } catch (Exception ex) {
            log.warn("Failed to send mail: {}", ex.getMessage());
        }
    }
}
