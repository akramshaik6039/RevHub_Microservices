package com.revhub.userservice.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private String profilePicture;
    private String bio;
    private Boolean isPrivate;
    private Boolean isVerified;
    private LocalDateTime createdDate;
}