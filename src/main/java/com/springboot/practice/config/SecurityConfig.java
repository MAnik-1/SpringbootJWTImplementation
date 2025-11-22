package com.springboot.practice.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.springboot.practice.exception.CustomAuthenticationEntryPoint;
import com.springboot.practice.filter.JwtFilter;
import com.springboot.practice.services.UserService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private UserService userService;
	
    @Autowired
	private JwtFilter jwtFilter;
	
	
	

//    public SecurityConfig(UserService userService, JwtFilter jwtFilter) {
//		super();
//		this.userService = userService;
//		this.jwtFilter = jwtFilter;
//	}

	
	@Bean
    PasswordEncoder passwordEncoder() {
		return NoOpPasswordEncoder.getInstance();
	}

    @Bean
    AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
		AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
		authenticationManagerBuilder.userDetailsService(userService).passwordEncoder(passwordEncoder());
		return authenticationManagerBuilder.build();
	}
    


//    @Bean
//    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//		
//		return http.csrf(csrf -> csrf.disable())
//		    .authorizeHttpRequests(authorizeHttpRequests ->authorizeHttpRequests
//		    .requestMatchers("/login").permitAll()
//		    .anyRequest().authenticated())
//		    .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
//		    .build();
//		
//		
//	}
    
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    	
        http.csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/login").permitAll() // Allow `/login` without authentication
                .requestMatchers("/beneficiary/**").authenticated() // Protect `/beneficiary` endpoints
                .anyRequest().authenticated() // Default rule for other requests
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.exceptionHandling(exception -> exception
        	    .authenticationEntryPoint(new CustomAuthenticationEntryPoint()));
        
        return http.build();
    }


}
