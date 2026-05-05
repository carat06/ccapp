package com.communitychallengeapp.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int categoryId;

    private String categoryName;
}