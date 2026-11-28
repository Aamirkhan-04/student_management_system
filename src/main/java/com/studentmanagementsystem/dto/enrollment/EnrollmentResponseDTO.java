package com.studentmanagementsystem.dto.enrollment;

import java.time.LocalDate;

import com.studentmanagementsystem.enums.EnrollmentStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentResponseDTO {

	private Long id;

    private Long studentId;
    private String studentName;

    private Long courseId;
    private String courseName;

    private LocalDate enrollmentDate;
    private EnrollmentStatus status;
}
