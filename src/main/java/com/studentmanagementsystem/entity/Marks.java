package com.studentmanagementsystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
	    name = "marks",
	    uniqueConstraints = {
	        @UniqueConstraint(
	            name = "uk_enrollment_assessment",
	            columnNames = {"enrollment_id", "assessment_name"}
	        )
	    }
	)
@Getter
@Setter
@NoArgsConstructor
public class Marks {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "enrollment_id" , nullable = false)
	private Enrollment enrollment;
	
	@Column(nullable = false)
	private String assessmentName;
	
	@Column(nullable = false)
	private Double maxMarks;
	
	 @Column(nullable = false)
	private Double obtainMarks; 
	 
	 @ManyToOne(fetch = FetchType.LAZY)
	 @JoinColumn(name = "entered_by" , nullable = false)
	 private User enteredBy;
}
