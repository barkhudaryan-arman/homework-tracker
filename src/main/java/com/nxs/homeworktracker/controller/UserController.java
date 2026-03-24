package com.nxs.homeworktracker.controller;

import com.nxs.homeworktracker.entity.Role;
import com.nxs.homeworktracker.entity.User;
import com.nxs.homeworktracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    record UserRegistrationRequest(String username, String password, Role role) {
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody UserRegistrationRequest request) {
        User newUser = userService.registerUser(request.username, request.password, request.role);
        return ResponseEntity.ok(newUser);
    }
}
