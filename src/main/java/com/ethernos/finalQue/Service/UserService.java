package com.ethernos.finalQue.Service;


import com.ethernos.finalQue.Entities.User;
import com.ethernos.finalQue.Exceptions.DuplicateResourceException;
import com.ethernos.finalQue.Exceptions.ResourceNotFoundException;
import com.ethernos.finalQue.Repo.UserRepo;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service

public class UserService {

    private final UserRepo userRepository;

    public UserService(UserRepo userRepository) {
        this.userRepository = userRepository;
    }




    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public List<User> getAllSortedusers(){
        return userRepository.findAll(Sort.by("username","email"));
    }

    public List<User> getAllUsersSortedByTimeCreated(){
        return userRepository.findAll(Sort.by("createdAt").descending());
    }
    public List<User> getAllUsersSortedByTimeUpdated(){
        return userRepository.findAll(Sort.by("updated"));
    }



    public User createUser(User user) {
        // check email
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already exists: " + user.getEmail());
        }
        // check username
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new DuplicateResourceException("Username already exists: " + user.getUsername());
        }
        user.setCreatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    public User updateUser(Long id, User userDetails) {
        User user = getUserById(id);


        // check email if changed
        if (!user.getEmail().equals(userDetails.getEmail()) &&
                userRepository.findByEmail(userDetails.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already exists: " + userDetails.getEmail());
        }

        // check username if changed
        if (!user.getUsername().equals(userDetails.getUsername()) &&
                userRepository.findByUsername(userDetails.getUsername()).isPresent()) {
            throw new DuplicateResourceException("Username already exists: " + userDetails.getUsername());
        }

        user.setFullName(userDetails.getFullName());
        user.setUsername(userDetails.getUsername());
        user.setEmail(userDetails.getEmail());
        user.setPassword(userDetails.getPassword());
        user.setAddress(userDetails.getAddress());
        return userRepository.save(user);
    }



    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }

    // DELETE
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }

 }
