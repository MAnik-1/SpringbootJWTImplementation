package com.springboot.practice.services;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.springboot.practice.models.User;
import com.springboot.practice.repos.BeneficiaryRepo;
import com.springboot.practice.repos.UserRepo;

@Service
public class UserService implements UserDetailsService {
	

	@Autowired
	private UserRepo userRepo;


    @Autowired
    private PasswordEncoder passwordEncoder; // Use Spring-managed PasswordEncoder

    public User saveUser(User user) {
        // Encode the password before saving
        //user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepo.save(user);
    }
    
//	public User saveUser(User user,PasswordEncoder passwordEncoder) {
//		user.setPassword(passwordEncoder.encode(user.getPassword()));
//		return userRepo.save(user);
//		
//	}


	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User user = userRepo.findByUsername(username);
		return org.springframework.security.core.userdetails.User
				.withUsername(user.getUsername())
				.password(user.getPassword())
				.roles(user.getRole())
				.build();
		
	
	}
	
	
//	  private Collection<? extends GrantedAuthority> getAuthorities(User user) {
//	        // You can return roles or authorities here, for example:
//	        return Arrays.asList(new SimpleGrantedAuthority("ROLE_USER"));
//	    }


		
	
}
