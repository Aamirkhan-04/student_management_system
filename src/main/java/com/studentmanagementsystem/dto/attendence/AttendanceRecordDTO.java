package com.studentmanagementsystem.dto.attendence;

import com.studentmanagementsystem.enums.AttendanceStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AttendanceRecordDTO {

    @NotNull(message = "Enrollment ID is required")
    @Positive(message = "Enrollment ID must be positive")
    private Long enrollmentId;

    @NotNull(message = "Attendance status is required")
    private AttendanceStatus status;
}