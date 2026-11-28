package com.studentmanagementsystem.service;

import org.springframework.security.authentication.AuthenticationManager; 
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.studentmanagementsystem.dto.auth.AuthLoginDTO;
import com.studentmanagementsystem.dto.auth.AuthRegisterDto;
import com.studentmanagementsystem.dto.auth.AuthResponseDTO;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;
import com.studentmanagementsystem.exception.DuplicateResourceException;
import com.studentmanagementsystem.repository.UserRepo;
import com.studentmanagementsystem.security.JwtService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final JwtService jwtService;
	private final UserRepo userRepo;
	private final AuthenticationManager authenticationManager;
	private final PasswordEncoder passwordEncoder;
	
	public AuthResponseDTO login(AuthLoginDTO login,HttpServletRequest request) {
		
		Authentication authentication = authenticationManager.authenticate(new 
				UsernamePasswordAuthenticationToken(
						login.getEmail(), login.getPassword()));
		
		UserDetails userDetails = (UserDetails)authentication.getPrincipal();
		
		User user = userRepo.findByEmail(login.getEmail()).orElseThrow(()->
		                      new BadCredentialsException("User not found"));
		String token = jwtService.generateToken(userDetails);
		
		
		return new AuthResponseDTO(
				token,
				"Bearer",
				user.getId(),
				user.getName(),
				user.getEmail(),
				user.getRole());
	}
	
	public User register(AuthRegisterDto register) {
		
		if (userRepo.existsByEmail(register.getEmail())) {
			throw new DuplicateResourceException(
					"Email Already exist "+ register.getEmail());
		}
		
		User user = new User();
		user.setName(register.getName());
		user.setEmail(register.getEmail());
		user.setPassword(passwordEncoder.encode(register.getPassword()));
		user.setRole(RoleName.STUDENT);
		return userRepo.save(user);
	}
}
