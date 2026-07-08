package com.rbu.Project1.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.rbu.Project1.entities.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTService {
	private final SecretKey  key;
	private final long expirationTime;
	
	public JWTService(@Value("${jwt.secret}") String secret, @Value("${jwt.expiration}") long expiration) {
		this.key = Keys.hmacShaKeyFor(secret.getBytes());
		this.expirationTime = expiration;
	}
	
	public String generateToken(String email, Long userId) {
		return Jwts.builder()
				.subject(email)
				.claim("userId", userId)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+expirationTime))
				.signWith(key)
				.compact();
	}
	
	public String extractEmail(String token) {
		return getClaims(token).getSubject();
	}
	
	public Long extractUserId(String token) {
		return getClaims(token).get("userId", Long.class);
	}
		
	private Claims getClaims(String token) {
		return Jwts.parser()
				.verifyWith(key)
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	
	public boolean isTokenValid(String token) {
		try {
			return getClaims(token).getExpiration().after(new Date());
		}
		catch (Exception e) {
			return false;
		}
	}


	

}
