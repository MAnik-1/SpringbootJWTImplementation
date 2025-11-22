package com.springboot.practice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.springboot.practice.Util.JwtUtil;
import com.springboot.practice.models.User;
import com.springboot.practice.services.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public String login(@RequestBody User user) throws Exception {
        if (userService.loadUserByUsername(user.getUsername()) != null) {
            return jwtUtil.generateToken(user.getUsername());
        }
        throw new Exception("Invalid username or password");
    }
}
