package com.studentmanagementsystem.dto.attendence;

import com.studentmanagementsystem.enums.AttendanceStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AttendanceUpdateDTO {

    @NotNull(message = "Attendance status is required")
    private AttendanceStatus status;
}