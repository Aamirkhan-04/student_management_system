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

import com.studentmanagementsystem.dto.teacher.TeacherRequestDTO;
import com.studentmanagementsystem.dto.teacher.TeacherResponseDTO;
import com.studentmanagementsystem.dto.teacher.TeacherUpdateRequestDTO;
import com.studentmanagementsystem.service.TeacherService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/teachers")
public class TeacherController {

	private final TeacherService teacherService;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<TeacherResponseDTO> createTeacher(@Valid
			     @RequestBody TeacherRequestDTO request, 
			     Authentication authentication){
		
		return ResponseEntity.status(HttpStatus.CREATED)
				 .body(teacherService.createTeacher(request, authentication.getName()));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping	
	public ResponseEntity<List<TeacherResponseDTO>> getAllTeachers(
			Authentication authentication){
		
		return ResponseEntity.ok(
				teacherService.getAllTeachers(authentication.getName()));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN' , 'TEACHER')")
	@GetMapping("/{id}")
	public ResponseEntity<TeacherResponseDTO> getTeacherById(
			@PathVariable Long id,Authentication authentication){
		
		return ResponseEntity.ok(
				teacherService.getTeacherById(id,authentication.getName()));
	}
	
	@PreAuthorize("hasRole('TEACHER')")
	@GetMapping("/me")
	public ResponseEntity<TeacherResponseDTO> getCurrentTeacher(
			Authentication authentication){
		
		return ResponseEntity.ok(
				teacherService.getCurrentTeacher(authentication.getName()));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<TeacherResponseDTO> updateTeacher(@PathVariable Long id,
			   @Valid @RequestBody TeacherUpdateRequestDTO request ,
			    Authentication authentication) {
		
		return ResponseEntity.ok(
				teacherService.updateTeacher(id, request, authentication.getName()));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTeacher(@PathVariable Long id,
			   Authentication authentication){
		
		teacherService.deleteTeacher(id, authentication.getName());
		System.out.println();
		return ResponseEntity.noContent().build();
	}
}
