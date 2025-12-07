package com.revhub.userservice.service;

import com.revhub.userservice.dto.RegisterRequest;
import com.revhub.userservice.dto.LoginRequest;
import com.revhub.userservice.dto.UserResponse;
import com.revhub.userservice.dto.AuthResponse;
import com.revhub.userservice.entity.User;
import com.revhub.userservice.repository.UserRepository;
import com.revhub.userservice.event.UserEvent;
import com.revhub.userservice.security.JwtUtil;
import com.revhub.userservice.client.PostServiceClient;
import com.revhub.userservice.client.SocialServiceClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private EmailVerificationService emailVerificationService;
    
    @Autowired
    private PostServiceClient postServiceClient;
    
    @Autowired
    private SocialServiceClient socialServiceClient;
    
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        
        String token = jwtUtil.generateToken(user.getUsername(), user.getId());
        return new AuthResponse(token, convertToResponse(user));
    }
    
    public String registerUser(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username is already taken");
        }
        
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already in use");
        }
        
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setIsVerified(false);
        user.setIsPrivate(false);
        
        User savedUser = userRepository.save(user);
        
        // Send verification email
        try {
            emailVerificationService.sendVerificationEmail(savedUser.getEmail());
        } catch (Exception e) {
            // Log but don't fail registration
            System.err.println("Failed to send verification email: " + e.getMessage());
        }
        
        // Publish user registered event asynchronously
        try {
            UserEvent event = UserEvent.userRegistered(savedUser.getId(), savedUser.getUsername(), savedUser.getEmail());
            kafkaTemplate.send("user-events", event);
        } catch (Exception e) {
            // Log but don't fail registration
        }
        
        return "User registered successfully! Please check your email for verification.";
    }
    
    public Optional<UserResponse> getUserById(Long id) {
        return userRepository.findById(id)
                .map(this::convertToResponse);
    }
    
    public Optional<UserResponse> getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(this::convertToResponse);
    }
    
    public List<UserResponse> searchUsers(String query) {
        return userRepository.findByUsernameContainingIgnoreCase(query)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    public UserResponse updateUser(Long id, UserResponse userUpdate) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setBio(userUpdate.getBio());
        user.setProfilePicture(userUpdate.getProfilePicture());
        user.setIsPrivate(userUpdate.getIsPrivate());
        
        User updatedUser = userRepository.save(user);
        
        // Publish user updated event asynchronously
        try {
            UserEvent event = UserEvent.userUpdated(updatedUser.getId(), updatedUser.getUsername(), updatedUser.getEmail());
            kafkaTemplate.send("user-events", event);
        } catch (Exception e) {
            // Log but don't fail update
        }
        
        return convertToResponse(updatedUser);
    }
    
    private UserResponse convertToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getProfilePicture(),
                user.getBio(),
                user.getIsPrivate(),
                user.getIsVerified(),
                user.getCreatedDate()
        );
    }
}