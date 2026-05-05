package com.communitychallengeapp.Service;

import com.communitychallengeapp.Entity.User;
import com.communitychallengeapp.Repository.UserRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public User registerUser(User request) {
    User user = new User();
    user.setUserName(request.getUserName());
    user.setEmail(request.getEmail());
    user.setPassword(request.getPassword());
    user.setTotalPoints(0);
    user.setStatus("ACTIVE");
    User saved = userRepository.save(user);
    return saved;
    }

    
    public User getUserById(int id)
    {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
      
    }

    
    public List<User> getAllUsers()
    {
        return userRepository.findAll();
    }

    public User updateUser(int id, User user){
        User existingUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User is not existing"));
        existingUser.setUserName(user.getUserName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());
        existingUser.setTotalPoints(user.getTotalPoints());
        existingUser.setStatus(user.getStatus());
        return userRepository.save(existingUser);
    }


    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }

}
