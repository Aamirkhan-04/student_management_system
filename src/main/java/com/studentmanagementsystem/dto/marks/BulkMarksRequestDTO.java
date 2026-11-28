
package com.studentmanagementsystem.dto.marks;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BulkMarksRequestDTO {

    @NotNull(message = "Course ID is required")
    @Positive(message = "Course ID must be positive")
    private Long courseId;

    @NotBlank(message = "Assessment name is required")
    private String assessmentName;

    @NotNull(message = "Maximum marks are required")
    @DecimalMin(value = "0.01", message = "Maximum marks must be greater than 0")
    @Digits(integer = 6, fraction = 2)
    private Double maxMarks;

    @NotEmpty(message = "Marks records are required")
    private List<@NotNull @Valid MarksRecordDTO> records;
}