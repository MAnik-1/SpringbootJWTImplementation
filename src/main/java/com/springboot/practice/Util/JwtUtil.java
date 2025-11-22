package com.springboot.practice.Util;

import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private final String SECRET_KEY = "asjkbahbdnejkndiuklwewe6f54efwfwfhebfwjhfwebcwhjfbwwf";
	
	
    
    // Generate SecretKey using Keys.hmacShaKeyFor() for the HMAC algorithm
    SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

	
	public String generateToken(String username){
		
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis()+1*60*60*1000))
				.signWith(key,io.jsonwebtoken.SignatureAlgorithm.HS256)
				.compact();
	}
	
	
	public String extractUsername(String token) {
		
		return extractClaim(token, Claims::getSubject);
	}
	
	public Date extractExpirationDate(String token) {
		
		return extractClaim(token, Claims::getExpiration);
	}
	
	public <T> T extractClaim(String token,Function<Claims, T> claimsResolver) {
		
		Claims claims = Jwts.parser().setSigningKey(key).parseClaimsJws(token).getBody();
		
		return claimsResolver.apply(claims);
	}
	
//	public boolean validateToken(String token,UserDetails userDetails) {
//		
//		return (extractUsername(token).equals(userDetails.getUsername()) && !isTokenExpired(token));
//	}
//	
	
    public boolean validateToken(String token,String username) {
		
		return (extractUsername(token).equals(username) && !isTokenExpired(token));
	}
	
	
	
	public boolean isTokenExpired(String token) {
		
		return extractExpirationDate(token).before(new Date());
	}

}
