package com.studentmanagementsystem.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.studentmanagementsystem.dto.enrollment.EnrollmentResponseDTO;
import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.Student;
import com.studentmanagementsystem.enums.EnrollmentStatus;

@Component
public class EnrollmentMapper {

	public Enrollment toEntity(Student student,Course course,
			  LocalDate enrollmentDate, EnrollmentStatus status) {
		
		Enrollment enrollment = new Enrollment();
		
		enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(enrollmentDate);
        enrollment.setStatus(status);
       
        return enrollment;
	}
	
	public EnrollmentResponseDTO toResponse(Enrollment enrollment) {
		 
		return new EnrollmentResponseDTO(
				enrollment.getId(),
                enrollment.getStudent().getId(),
                enrollment.getStudent().getUser().getName(),
                enrollment.getCourse().getId(),
                enrollment.getCourse().getTitle(),
                enrollment.getEnrollmentDate(),
                enrollment.getStatus());
	}
}
