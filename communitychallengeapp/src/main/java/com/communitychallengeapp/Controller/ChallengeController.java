package com.communitychallengeapp.Controller;

import com.communitychallengeapp.Entity.Challenge;
import com.communitychallengeapp.Service.ChallengeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/challenges")
@CrossOrigin(origins = "http://localhost:5173")
public class ChallengeController {

    private final ChallengeService challengeService;

    public ChallengeController(ChallengeService challengeService) {
        this.challengeService = challengeService;
    }

    @PostMapping
    public Challenge createChallenge(@RequestBody Challenge challenge) {
        return challengeService.createChallenge(challenge);
    }

    @GetMapping
    public List<Challenge> getAllChallenges() {
        return challengeService.getAllChallenges();
    }

    @GetMapping("/{id}")
    public Challenge getChallenge(@PathVariable int id) {
        return challengeService.getChallengeById(id);
    }

    @PutMapping("/{id}")
    public Challenge updateChallenge(@PathVariable int id,
                                     @RequestBody Challenge challenge) {
        return challengeService.updateChallenge(id, challenge);
    }

    @DeleteMapping("/{id}")
    public String deleteChallenge(@PathVariable int id) {
        challengeService.deleteChallenge(id);
        return "Challenge deleted successfully";
    }
}