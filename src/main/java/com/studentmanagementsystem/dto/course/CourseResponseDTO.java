package com.studentmanagementsystem.dto.course;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponseDTO {

	private Long id;
	private String courseCode;
	private String title;
	private String description;

	private Long teacherId;
	private String teacherName;

	private boolean active;
}
