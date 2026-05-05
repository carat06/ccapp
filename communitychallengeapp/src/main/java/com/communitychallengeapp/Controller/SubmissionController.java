package com.communitychallengeapp.Controller;

import com.communitychallengeapp.Entity.Submission;
import com.communitychallengeapp.Service.SubmissionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/submissions")
@CrossOrigin(origins = "http://localhost:5173")
public class SubmissionController {

    private final SubmissionService submissionService;
    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping
    public Submission create(@RequestBody Submission submission) {
        return submissionService.createSubmission(submission);
    }

    @GetMapping
    public List<Submission> getAll() {
        return submissionService.getAllSubmissions();
    }

    @GetMapping("/{id}")
    public Submission getById(@PathVariable int id) {
        return submissionService.getSubmissionById(id);
    }

    @PutMapping("/{id}")
    public Submission update(@PathVariable int id,
                             @RequestBody Submission submission) {
        return submissionService.updateSubmission(id, submission);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        submissionService.deleteSubmission(id);
        return "Submission deleted successfully";
    }
}