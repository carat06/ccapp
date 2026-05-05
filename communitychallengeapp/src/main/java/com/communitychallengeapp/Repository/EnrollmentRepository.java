package com.communitychallengeapp.Repository;
import com.communitychallengeapp.Entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {

    List<Enrollment> findByUser_UserId(int userId);

    List<Enrollment> findByChallenge_ChallengeId(int challengeId);
}