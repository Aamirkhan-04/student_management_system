package com.studentmanagementsystem.entity;

import java.time.LocalDate;

import com.studentmanagementsystem.enums.AttendanceStatus;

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
	    name = "attendance",
	    uniqueConstraints = {
	        @UniqueConstraint(
	            name = "uk_enrollment_attendance_date",
	            columnNames = {"enrollment_id", "attendance_date"}
	        )
	    }
	)
@Getter
@Setter
@NoArgsConstructor
public class Attendance {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enrollment_id", nullable = false)
	private Enrollment enrollment;
	
	@Column(nullable = false)
	 private LocalDate attendanceDate;
	 
	 @Enumerated(EnumType.STRING)
	 @Column(nullable = false)
	 private AttendanceStatus status;
	 
	 @ManyToOne(fetch = FetchType.LAZY)
	 @JoinColumn(name = "marked_by", nullable = false)
	 private User markedBy;
}
