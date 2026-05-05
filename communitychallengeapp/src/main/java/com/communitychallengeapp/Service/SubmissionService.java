package com.communitychallengeapp.Service;

import com.communitychallengeapp.Entity.Submission;
import com.communitychallengeapp.Repository.SubmissionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;

    public SubmissionService(SubmissionRepository submissionRepository) {
        this.submissionRepository = submissionRepository;
    }

    public Submission createSubmission(Submission submission) {
        submission.setSubmittedAt(LocalDateTime.now());
        submission.setStatus("PENDING");
        return submissionRepository.save(submission);
    }

    public Submission getSubmissionById(int id) {
        return submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
    }

    public List<Submission> getAllSubmissions() {
        return submissionRepository.findAll();
    }

    public Submission updateSubmission(int id, Submission updated) {
        Submission sub = getSubmissionById(id);

        sub.setStatus(updated.getStatus());
        sub.setProof(updated.getProof());
        sub.setSubmissionDate(updated.getSubmissionDate());

        return submissionRepository.save(sub);
    }

    public void deleteSubmission(int id) {
        submissionRepository.deleteById(id);
    }
}