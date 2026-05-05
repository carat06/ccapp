package com.communitychallengeapp.Service;
import com.communitychallengeapp.Entity.Enrollment;
import com.communitychallengeapp.Repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment enroll(Enrollment enrollment) {
        enrollment.setEnrollmentDate(LocalDateTime.now());
        enrollment.setStatus("ACTIVE");
        return enrollmentRepository.save(enrollment);
    }

    public Enrollment getEnrollmentById(int id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment updateEnrollment(int id, Enrollment updated) {
        Enrollment enrollment = getEnrollmentById(id);

        enrollment.setStatus(updated.getStatus());
        enrollment.setUser(updated.getUser());
        enrollment.setChallenge(updated.getChallenge());

        return enrollmentRepository.save(enrollment);
    }

    public void deleteEnrollment(int id) {
        enrollmentRepository.deleteById(id);
    }
}