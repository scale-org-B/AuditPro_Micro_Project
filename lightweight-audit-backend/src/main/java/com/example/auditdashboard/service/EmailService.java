package com.example.auditdashboard.service;
 
public interface EmailService {
    void sendTemporaryPassword(String toEmail, String username, String temporaryPassword);
}