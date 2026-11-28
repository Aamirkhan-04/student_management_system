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

import com.studentmanagementsystem.dto.marks.BulkMarksRequestDTO;
import com.studentmanagementsystem.dto.marks.MarksRequestDTO;
import com.studentmanagementsystem.dto.marks.MarksResponseDTO;
import com.studentmanagementsystem.dto.marks.MarksUpdateDTO;
import com.studentmanagementsystem.service.MarksService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/marks")
public class MarksController {

	private final MarksService service;
	
	@PreAuthorize("hasRole('TEACHER')")
	@PostMapping
	public ResponseEntity<MarksResponseDTO> createMarks(
			@Valid @RequestBody MarksRequestDTO requestDTO,
			Authentication authentication){
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(service.createMarks(requestDTO,
						authentication.getName()));
	}
	
	@PreAuthorize("hasRole('TEACHER')")
	@PostMapping("/bulk")
	public ResponseEntity<List<MarksResponseDTO>> createBulkMarks(
			 @Valid @RequestBody BulkMarksRequestDTO request,
			 Authentication authentication){
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(service.createBulkMarks(request, 
						authentication.getName()));
	}
	
	@PreAuthorize("hasRole('STUDENT')")
	@GetMapping("/me")
	public ResponseEntity<List<MarksResponseDTO>> getCurrentStudentMarks(
			Authentication authentication){
		
		return ResponseEntity.ok(
				service.getCurrentStudentMarks(authentication.getName()));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
	@GetMapping("/enrollment/{enrollmentId}")
	public ResponseEntity<List<MarksResponseDTO>>getEnrollmentMarks(
			@PathVariable Long enrollmentId,Authentication authentication){
		
		return ResponseEntity.ok(
				service.getEnrollmentMarks(enrollmentId,authentication.getName()));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    @GetMapping("/course/{courseId}")
	public ResponseEntity<List<MarksResponseDTO>> getCourseMarks(
			 @PathVariable Long courseId,Authentication authentication){
		
		return ResponseEntity.ok(
				service.getCourseMarks(courseId,authentication.getName()));
	}
	
	@PreAuthorize("hasRole('TEACHER')")
	@PatchMapping("/{id}")
	public ResponseEntity<MarksResponseDTO> updateMarks(
			@PathVariable Long id,
			@Valid @RequestBody MarksUpdateDTO request,
			Authentication authentication){
		
		return ResponseEntity.ok(
				service.updateMarks(id, request,
						authentication.getName()));
	}
}
