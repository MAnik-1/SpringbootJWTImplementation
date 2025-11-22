package com.springboot.practice.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.practice.models.User;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

	
	User findByUsername(String username);
}
