package com.communitychallengeapp.Repository;

import com.communitychallengeapp.Entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission, Integer> {

    List<Submission> findByUser_UserId(int userId);

    List<Submission> findByChallenge_ChallengeId(int challengeId);
}