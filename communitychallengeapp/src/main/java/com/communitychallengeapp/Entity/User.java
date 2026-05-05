package com.communitychallengeapp.Entity;

import lombok.Data;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Data
@Entity
@Table(name = "users")
public class User {
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;
    private String userName;
    private String email;
    private LocalDateTime createdAt;
    private String password;
    private String role;
    private String status;
    private long totalPoints;
}