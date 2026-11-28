package com.studentmanagementsystem.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private final SecretKey secretKey;

	private final long expirationTime;
	
	public JwtService(
			@Value("${app.jwt.secret}") String secret, 
			@Value("${app.jwt.expiration}")long expirationTime) {
		
		this.secretKey=Keys.hmacShaKeyFor(
				  Decoders.BASE64.decode(secret)
				);
		this.expirationTime=expirationTime;
	}
	
	public String generateToken(UserDetails userDetails ) {
		
		Date issueAt=new Date();
		
		Date expiration =new Date(issueAt.getTime()+ expirationTime);
		
		return Jwts.builder()
				.subject(userDetails.getUsername())
				.issuedAt(issueAt)
				.expiration(expiration)
				.signWith(secretKey)
				.compact();
	}
	
	public String extractEmail(String token) {
		return extractAllClaims(token).getSubject();
	}
	
	public boolean isTokenValid(String token , UserDetails userDetails) {
		String username  = extractEmail(token);
		
		return username.equals(userDetails.getUsername())
				&& extractAllClaims(token)
				  .getExpiration()
				  .after(new Date());
	}
	
	public Claims  extractAllClaims(String token) {
		return Jwts.parser()
				.verifyWith(secretKey)
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
}
