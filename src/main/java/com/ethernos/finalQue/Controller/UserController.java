package com.ethernos.finalQue.Controller;


import com.ethernos.finalQue.Entities.User;

import com.ethernos.finalQue.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        User savedUser = userService.createUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // READ - get all
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // READ - get all sorted by username & email
    @GetMapping("/sorted")
    public ResponseEntity<List<User>> getAllSortedUsers() {
        return ResponseEntity.ok(userService.getAllSortedusers());
    }

    // READ - get all sorted by createdAt
    @GetMapping("/sorted/created")
    public ResponseEntity<List<User>> getAllUsersSortedByCreatedAt() {
        return ResponseEntity.ok(userService.getAllUsersSortedByTimeCreated());
    }

    // READ - get all sorted by updatedAt
    @GetMapping("/sorted/updated")
    public ResponseEntity<List<User>> getAllUsersSortedByUpdatedAt() {
        return ResponseEntity.ok(userService.getAllUsersSortedByTimeUpdated());
    }

    // READ - get by id
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody User user) {
        User updated = userService.updateUser(id, user);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
