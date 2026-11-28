package com.studentmanagementsystem.controller;

import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentmanagementsystem.dto.auth.AuthLoginDTO;
import com.studentmanagementsystem.dto.auth.AuthRegisterDto;
import com.studentmanagementsystem.dto.auth.AuthResponseDTO;
import com.studentmanagementsystem.service.AuthService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;
	
	@PostMapping("/login")
	public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody
			    AuthLoginDTO login,HttpServletRequest request){
		AuthResponseDTO login2 = authService.login(login, request);
		
		return ResponseEntity.ok(login2);
	}
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@Valid @RequestBody
			        AuthRegisterDto register){
		 authService.register(register);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body("User registered successfully");
	}
}
