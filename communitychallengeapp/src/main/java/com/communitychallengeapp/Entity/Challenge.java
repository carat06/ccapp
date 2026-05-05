package com.communitychallengeapp.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table
public class Challenge {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int challengeId;

    private String challengeName;

    private String description;

    private String rules;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}