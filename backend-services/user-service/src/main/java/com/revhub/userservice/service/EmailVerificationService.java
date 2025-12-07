package com.revhub.userservice.service;

import com.revhub.userservice.entity.EmailVerification;
import com.revhub.userservice.entity.User;
import com.revhub.userservice.repository.EmailVerificationRepository;
import com.revhub.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailVerificationService {
    
    private final EmailVerificationRepository emailVerificationRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;
    
    @Value("${otp.expiration:300000}")
    private long otpExpiration;
    
    @Transactional
    public String sendVerificationEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (user.isEmailVerified()) {
            return "Email already verified";
        }
        
        String otp = generateOtp();
        LocalDateTime expiryTime = LocalDateTime.now().plusSeconds(otpExpiration / 1000);
        
        EmailVerification verification = new EmailVerification();
        verification.setEmail(email);
        verification.setOtp(otp);
        verification.setExpiryTime(expiryTime);
        
        emailVerificationRepository.save(verification);
        emailService.sendOtpEmail(email, otp);
        
        return "Verification email sent successfully";
    }
    
    @Transactional
    public String verifyOTP(String email, String otp) {
        EmailVerification verification = emailVerificationRepository
                .findByEmailAndOtpAndVerifiedFalse(email, otp)
                .orElseThrow(() -> new RuntimeException("Invalid OTP"));
        
        if (verification.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }
        
        verification.setVerified(true);
        emailVerificationRepository.save(verification);
        
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setEmailVerified(true);
        userRepository.save(user);
        
        return "Email verified successfully";
    }
    
    private String generateOtp() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(1000000));
    }
}