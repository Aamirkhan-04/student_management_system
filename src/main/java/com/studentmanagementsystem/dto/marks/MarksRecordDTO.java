
package com.studentmanagementsystem.dto.marks;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MarksRecordDTO {

    @NotNull(message = "Enrollment ID is required")
    @Positive(message = "Enrollment ID must be positive")
    private Long enrollmentId;

    @NotNull(message = "Obtained marks are required")
    @DecimalMin(value = "0.0", message = "Obtained marks cannot be negative")
    @Digits(integer = 6, fraction = 2,
            message = "Obtained marks can have up to 2 decimal places")
    private Double obtainedMarks;
}
