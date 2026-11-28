package com.studentmanagementsystem.entity;

import java.time.LocalDate;

import com.studentmanagementsystem.enums.EnrollmentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
	    name = "enrollments",
	    uniqueConstraints = {
	        @UniqueConstraint(
	            name = "uk_student_course",
	            columnNames = {"student_id", "course_id"}
	        )
	    }
	)
@Getter
@Setter
@NoArgsConstructor
public class Enrollment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
	private Student student;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
	private Course course;
	
	@Column(nullable = false)
	private  LocalDate enrollmentDate;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private EnrollmentStatus status;
}
