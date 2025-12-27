package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserService {
    
    @Autowired
    UserRepo userRepo;
    
    public User createUser(User user) {
        return userRepo.save(user);
    }
    
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
    
    public User getUserById(Long id) {
        return userRepo.findById(id).orElse(null);
    }
    
    public User updateUser(long id, User newUser) {
        if(!userRepo.existsById(id)) {
            return null;
        }
        User existing = userRepo.findById(id).orElse(null);
        if(existing != null) {
            existing.setUsername(newUser.getUsername());
            existing.setEmail(newUser.getEmail());
            existing.setRole(newUser.getRole());
            return userRepo.save(existing);
        }
        return null;
    }
    
    public List<User> getUsersByRole(String role) {
        return userRepo.findByRole(role);
    }
    
    public List<User> getUserByUsernameAndRole(String username, String role) {
        return userRepo.findByUsernameAndRole(username, role);
    }
}
