package com.springboot.practice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.practice.models.User;
import com.springboot.practice.repos.UserRepo;

@RestController
@RequestMapping("/home")
public class UserController {

	@Autowired
	private UserRepo userRepo;
	
	@PostMapping("/saveUser")
	public User saveUser(@RequestBody User user) {
		User savedUser = userRepo.save(user);
		return savedUser;
	}
}
