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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.studentmanagementsystem.dto.course.CourseRequestDTO;
import com.studentmanagementsystem.dto.course.CourseResponseDTO;
import com.studentmanagementsystem.service.CourseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/course")
public class CourseController {

	private final CourseService courseService;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<CourseResponseDTO> createCourse(@Valid
			   @RequestBody CourseRequestDTO requestDTO,
			   Authentication authentication){
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(courseService.createCourse(requestDTO, authentication.getName()));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public ResponseEntity<List<CourseResponseDTO>> getAllCourses(
			Authentication authentication){
		
		return ResponseEntity.ok(
				courseService.getAllCourses(authentication.getName()));
	}
	
	@PreAuthorize("hasRole('STUDENT')")
	@GetMapping("/available")
	public ResponseEntity<List<CourseResponseDTO>> getAvailableCourses(
			Authentication authentication){
		
		return ResponseEntity.ok(
				courseService.getAvailableCourses(authentication.getName()));
	}
	
	@PreAuthorize("hasRole('TEACHER')")
    @GetMapping("/teaching")
	public ResponseEntity<List<CourseResponseDTO>> getCurrentTeacherCourses(
			Authentication authentication){
		
		return ResponseEntity.ok(
				courseService.getCurrentTeacherCourses(authentication.getName()));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
	@GetMapping("/{id}")
	public ResponseEntity<CourseResponseDTO> getCourseById(@PathVariable Long id,
			    Authentication authentication) {
	
		return ResponseEntity.ok(
				courseService.getCourseById(id, authentication.getName()));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<CourseResponseDTO> updateCourse(@PathVariable
			 Long id, @Valid @RequestBody CourseRequestDTO request,
			   Authentication authentication){
		
		return ResponseEntity.ok(
				courseService.updateCourse(id, request, authentication.getName()));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PatchMapping("/{id}/status")
	public ResponseEntity<CourseResponseDTO> updateCourseStatus(
	        @PathVariable Long id,
	        @RequestParam boolean active,
	        Authentication authentication) {

	    return ResponseEntity.ok(
	            courseService.updateCourseStatus(
	                    id, active, authentication.getName()));
	}
}
