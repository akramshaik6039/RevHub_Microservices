package com.revhub.userservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {
    
    private final JavaMailSender mailSender;
    
    public void sendOtpEmail(String to, String otp) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("akramshaik6039@gmail.com");
            message.setTo(to);
            message.setSubject("RevHub - Email Verification OTP");
            message.setText("Dear User,\n\nYour OTP for email verification is: " + otp + "\n\nThis OTP will expire in 5 minutes.\n\nThank you,\nRevHub Team");
            
            mailSender.send(message);
            log.info("OTP email sent successfully to: {}", to);
        } catch (Exception e) {
            log.error("Failed to send OTP email to: {}", to, e);
            throw new RuntimeException("Failed to send verification email. Please try again.");
        }
    }
    
    public void sendPasswordResetEmail(String to, String resetToken) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("RevHub - Password Reset");
            message.setText("Click the link to reset your password: http://localhost:4200/reset-password?token=" + resetToken + "\nThis link will expire in 15 minutes.");
            
            mailSender.send(message);
            log.info("Password reset email sent to: {}", to);
        } catch (Exception e) {
            log.error("Failed to send password reset email to: {}", to, e);
            throw new RuntimeException("Failed to send email");
        }
    }
}