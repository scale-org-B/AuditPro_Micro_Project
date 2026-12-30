package com.example.auditdashboard.service.impl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.auditdashboard.service.EmailService;

@Service
public class EmailServiceImpl implements EmailService {
 
    private final JavaMailSender mailSender;
    
 
    public EmailServiceImpl(JavaMailSender mailSender) {
		super();
		this.mailSender = mailSender;
	}


	@Override
    public void sendTemporaryPassword(String toEmail, String username, String temporaryPassword) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Your Temporary Password - LATS");
        message.setText(
                "Hello " + username + ",\n\n" +
                "Your temporary password is: " + temporaryPassword + "\n" +
                "Please login and change it immediately."
        );
        mailSender.send(message);
    }
}