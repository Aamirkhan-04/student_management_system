package com.studentmanagementsystem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentmanagementsystem.dto.student.StudentRequestDTO;
import com.studentmanagementsystem.dto.student.StudentResponseDTO;
import com.studentmanagementsystem.service.StudentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/student")
public class StudentController {

	private final StudentService service;
	
	@PostMapping
	@PreAuthorize("hasRole('STUDENT')")
	public ResponseEntity<StudentResponseDTO> createStudent(@Valid
			   @RequestBody StudentRequestDTO request, 
			     Authentication authentication){
		
		return ResponseEntity.status(HttpStatus.CREATED)
				 .body(service.createStudent(authentication.getName(), request));
	}
	
	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<StudentResponseDTO>> getAllStudents(
			 Authentication authentication){
		
		return ResponseEntity.ok(
				service.getAllStudents(authentication.getName()));
	}
	
	@GetMapping("/me")
	@PreAuthorize("hasRole('STUDENT')")
	public ResponseEntity<StudentResponseDTO> getCurrentStudent(
			 Authentication authentication){
		
		return ResponseEntity.ok(
				service.getCurrentStudent(authentication.getName()));
	}
	
	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
	public ResponseEntity<StudentResponseDTO> getStudentyId(@PathVariable 
			                      Long id,Authentication authentication){
		
		return ResponseEntity.ok(
				service.getStudentById(id, authentication.getName()));
	}
	
	@PutMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
	public ResponseEntity<StudentResponseDTO> updateStudent(
			@PathVariable Long id, @Valid @RequestBody StudentRequestDTO request,
			Authentication authentication){
		
		return ResponseEntity.ok(
				service.updateStudent(id, request, authentication.getName()));
	}
	
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> deleteStudent(
			 @PathVariable Long id,Authentication authentication){
		
		service.deleteStudent(id, authentication.getName());
		
		return ResponseEntity.noContent().build();
	}
}
