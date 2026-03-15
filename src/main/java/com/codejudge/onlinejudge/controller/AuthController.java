package com.codejudge.onlinejudge.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.codejudge.onlinejudge.dto.RegisterRequest;
import com.codejudge.onlinejudge.entity.User;
import com.codejudge.onlinejudge.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody RegisterRequest request) {

        return userService.registerUser(request);
    }
}