
package com.studentmanagementsystem.dto.enrollment;

import com.studentmanagementsystem.enums.EnrollmentStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EnrollmentStatusUpdateDTO {

    @NotNull(message = "Enrollment status is required")
    private EnrollmentStatus status;
}
