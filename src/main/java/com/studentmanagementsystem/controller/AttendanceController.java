package com.studentmanagementsystem.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.studentmanagementsystem.dto.attendence.AttendanceRequestDTO;
import com.studentmanagementsystem.dto.attendence.AttendanceResponseDTO;
import com.studentmanagementsystem.dto.attendence.AttendanceUpdateDTO;
import com.studentmanagementsystem.dto.attendence.BulkAttendanceRequestDTO;
import com.studentmanagementsystem.service.AttendanceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

	private final AttendanceService attendanceService;
	
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
	@PostMapping
	public ResponseEntity<AttendanceResponseDTO> markAttendance(
			@Valid @RequestBody AttendanceRequestDTO request,
			Authentication authentication){
		
		return ResponseEntity.status(HttpStatus.CREATED)
				 .body(attendanceService.markAttendance(
						 request,authentication.getName()));
	}
    
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
	@PostMapping("/bulk")
    public ResponseEntity<List<AttendanceResponseDTO>> markBulkAttendance(
    		@Valid @RequestBody BulkAttendanceRequestDTO request,
    		Authentication authentication){
    	
    	return ResponseEntity.status(HttpStatus.CREATED)
    			.body(attendanceService.markBulkAttendance(
    					request, authentication.getName()));
    }
    
    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/me")
    public ResponseEntity<List<AttendanceResponseDTO>> getCurrentStudentAttendance(
    		Authentication authentication){
    	
    	return ResponseEntity.ok(
    			attendanceService.getCurrentStudentAttendance(authentication.getName()));
    }
    
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
	@GetMapping("/course/{courseId}")
    public ResponseEntity<List<AttendanceResponseDTO>> getCourseAttendance(
    		@PathVariable Long courseId, @RequestParam(required = false)
    		@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    		LocalDate attendanceDate,
    		Authentication authentication){
    	
    	return ResponseEntity.ok(
    			attendanceService.getCourseAttendance(courseId, 
    					attendanceDate,authentication.getName() ));
    }
    
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
    @GetMapping("/enrollment/{enrollmentId}")
    public ResponseEntity<List<AttendanceResponseDTO>> getEnrollmentAttendance(
    		@PathVariable Long enrollmentId,
    		Authentication authentication){
    	
    	return ResponseEntity.ok(
    			attendanceService.getEnrollmentAttendance(enrollmentId,
    					authentication.getName()));
    }
    
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    @PatchMapping("/{id}")
    public ResponseEntity<AttendanceResponseDTO> updateAttendance(
    	     @PathVariable Long id, 
    	     @Valid @RequestBody AttendanceUpdateDTO request,
    	      Authentication authentication){
    	
    	return ResponseEntity.ok(
    			attendanceService.updateAttendance(id, 
    					request, authentication.getName()));
    }
}
