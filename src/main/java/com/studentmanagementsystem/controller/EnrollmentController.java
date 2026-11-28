package com.studentmanagementsystem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentmanagementsystem.dto.enrollment.EnrollmentRequestDTO;
import com.studentmanagementsystem.dto.enrollment.EnrollmentResponseDTO;
import com.studentmanagementsystem.dto.enrollment.EnrollmentStatusUpdateDTO;
import com.studentmanagementsystem.service.EnrollmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/Enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

	private final EnrollmentService enrollmentService;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<EnrollmentResponseDTO> createEnrollment(
			@Valid @RequestBody EnrollmentRequestDTO request,
			Authentication authentication){
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(enrollmentService.createEnrollment(request, authentication.getName()));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public ResponseEntity<List<EnrollmentResponseDTO>> getAllEnrollments(
			Authentication authentication){
		
		return ResponseEntity.ok(
				enrollmentService.getAllEnrollments(authentication.getName()));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
	@GetMapping("/{id}")
	public ResponseEntity<EnrollmentResponseDTO> getEnrollmentById(@PathVariable
			 Long id ,  Authentication authentication){
		
		return ResponseEntity.ok(
				enrollmentService.getEnrollmentById(
						id,authentication.getName()));
	}
	
	@PreAuthorize("hasRole('STUDENT')")
	@GetMapping("/me")
	public ResponseEntity<List<EnrollmentResponseDTO>> getCurrentStudentEnrollments(
			Authentication authentication){
		return ResponseEntity.ok(
				enrollmentService.getCurrentStudentEnrollments(
						authentication.getName()));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
	@GetMapping("/course/{courseId}")
	public ResponseEntity<List<EnrollmentResponseDTO>> getCourseEnrollments(
			@PathVariable Long courseId, Authentication authentication){
		
		return ResponseEntity.ok(
				enrollmentService.getCourseEnrollments(
						courseId,authentication.getName()));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PatchMapping("/{id}/status")
	public ResponseEntity<EnrollmentResponseDTO> updateEnrollmentStatus(
			@PathVariable Long id,
			@Valid @RequestBody EnrollmentStatusUpdateDTO request,
			  Authentication authentication){
		
		return ResponseEntity.ok(
				enrollmentService.updateEnrollmentStatus(id, 
						request, authentication.getName()));
	}
}
