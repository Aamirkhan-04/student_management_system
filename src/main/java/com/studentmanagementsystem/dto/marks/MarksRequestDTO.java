
package com.studentmanagementsystem.dto.marks;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MarksRequestDTO {

    @NotNull(message = "Enrollment ID is required")
    @Positive(message = "Enrollment ID must be positive")
    private Long enrollmentId;

    @NotBlank(message = "Assessment name is required")
    private String assessmentName;

    @NotNull(message = "Maximum marks are required")
    @DecimalMin(value = "0.01", message = "Maximum marks must be greater than 0")
    @Digits(integer = 6, fraction = 2, 
            message = "Maximum marks can have up to 2 decimal places")
    private Double maxMarks;

    @NotNull(message = "Obtained marks are required")
    @DecimalMin(value = "0.0", message = "Obtained marks cannot be negative")
    @Digits(integer = 6, fraction = 2, 
            message = "Obtained marks can have up to 2 decimal places")
    private Double obtainedMarks;
}
