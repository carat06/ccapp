package com.communitychallengeapp.Repository;

import com.communitychallengeapp.Entity.Challenge;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChallengeRepository extends JpaRepository<Challenge, Integer> {

    List<Challenge> findByCategory_CategoryId(int categoryId);
}