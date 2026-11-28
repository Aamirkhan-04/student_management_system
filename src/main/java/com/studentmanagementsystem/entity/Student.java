package com.studentmanagementsystem.entity;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne(fetch = FetchType.LAZY , optional = false,cascade = CascadeType.REMOVE)
	@JoinColumn(name = "user_id" , nullable = false , unique = true)
	private User user;
	
	@Column(nullable = false , unique = true)
	private String studentNumber;
	
	private LocalDate dateOfBirth;
	
	private String phone;
	
	@Column(length = 500)
	private String address;
	
	private LocalDate admissionDate;
}
