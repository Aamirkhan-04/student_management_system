package com.studentmanagementsystem.dto.attendence;

import java.time.LocalDate;

import com.studentmanagementsystem.enums.AttendanceStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceResponseDTO {

	 private Long id;

	    private Long enrollmentId;

	    private String studentName;
	    private String courseName;

	    private LocalDate attendanceDate;

	    private AttendanceStatus status;

	    private String markedBy;
	
}
