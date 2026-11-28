package com.studentmanagementsystem.dto.student;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO {

	  private Long id;
	    private Long userId;

	    private String name;
	    private String email;

	    private String studentNumber;
	    private LocalDate dateOfBirth;
	    private String phone;
	    private String address;
	    private LocalDate admissionDate;
}
