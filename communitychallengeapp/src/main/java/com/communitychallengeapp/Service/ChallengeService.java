package com.communitychallengeapp.Service;

import com.communitychallengeapp.Entity.Challenge;
import com.communitychallengeapp.Repository.ChallengeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChallengeService {

    private final ChallengeRepository challengeRepository;

    public ChallengeService(ChallengeRepository challengeRepository) {
        this.challengeRepository = challengeRepository;
    }

    public Challenge createChallenge(Challenge challenge) {
        return challengeRepository.save(challenge);
    }

    public Challenge getChallengeById(int id) {
        return challengeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Challenge not found"));
    }

    public List<Challenge> getAllChallenges() {
        return challengeRepository.findAll();
    }

    public Challenge updateChallenge(int id, Challenge challengeDetails) {
        Challenge challenge = getChallengeById(id);

        challenge.setChallengeName(challengeDetails.getChallengeName());
        challenge.setDescription(challengeDetails.getDescription());
        challenge.setRules(challengeDetails.getRules());
        challenge.setCategory(challengeDetails.getCategory());

        return challengeRepository.save(challenge);
    }

    public void deleteChallenge(int id) {
        challengeRepository.deleteById(id);
    }
}