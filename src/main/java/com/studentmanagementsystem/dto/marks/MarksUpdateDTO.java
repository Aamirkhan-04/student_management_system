
package com.studentmanagementsystem.dto.marks;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MarksUpdateDTO {

    @NotBlank(message = "Assessment name is required")
    private String assessmentName;

    @NotNull(message = "Maximum marks are required")
    @DecimalMin(value = "0.01", message = "Maximum marks must be greater than 0")
    @Digits(integer = 6, fraction = 2)
    private Double maxMarks;

    @NotNull(message = "Obtained marks are required")
    @DecimalMin(value = "0.0", message = "Obtained marks cannot be negative")
    @Digits(integer = 6, fraction = 2)
    private Double obtainedMarks;
}