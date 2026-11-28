package com.studentmanagementsystem.dto.teacher;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TeacherResponseDTO {

	private Long id;
	private Long userId;

	private String name;
	private String email;

	private String employeeNumber;
	private String department;
	private String phone;
}
