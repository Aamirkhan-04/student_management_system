package com.studentmanagementsystem.dto.marks;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class MarksResponseDTO {

	private Long id;

	private Long enrollmentId;

	private String studentName;
	private String courseName;

	private String assessmentName;

	private Double maxMarks;
	private Double obtainedMarks;

	private String enteredBy;
}
