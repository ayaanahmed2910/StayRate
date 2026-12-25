package com.stayrate.userservice.controller;

import com.stayrate.userservice.dto.UserRequest;
import com.stayrate.userservice.dto.UserResponse;
import com.stayrate.userservice.entity.User;
import com.stayrate.userservice.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class userController {

    private final UserService userservice;

    // create
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request) {
        // Copy ONLY the allowed fields from the request (DTO) into a new entity
        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setAbout(request.about());

        User saved = userservice.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(saved));
    }

    // get single
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getStringUser(@PathVariable String userId) {
        User user = userservice.getUser(userId);
        return ResponseEntity.ok(UserResponse.from(user));
    }

    // get all
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUser() {
        List<UserResponse> allUsers = userservice.getAllUser()
                .stream()
                .map(UserResponse::from)
                .toList();
        return ResponseEntity.ok(allUsers);
    }

}
