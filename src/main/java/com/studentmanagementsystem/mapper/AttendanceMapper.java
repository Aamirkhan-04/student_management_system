package com.studentmanagementsystem.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.studentmanagementsystem.dto.attendence.AttendanceRequestDTO;
import com.studentmanagementsystem.dto.attendence.AttendanceResponseDTO;
import com.studentmanagementsystem.entity.Attendance;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.AttendanceStatus;

@Component
public class AttendanceMapper {

    public Attendance toEntity(
            AttendanceRequestDTO request,
            Enrollment enrollment,
            User markedBy) {

        return toEntity(
                request.getAttendanceDate(),
                request.getStatus(),
                enrollment,
                markedBy);
    }

    public Attendance toEntity(
            LocalDate attendanceDate,
            AttendanceStatus status,
            Enrollment enrollment,
            User markedBy) {

        Attendance attendance = new Attendance();

        attendance.setEnrollment(enrollment);
        attendance.setAttendanceDate(attendanceDate);
        attendance.setStatus(status);
        attendance.setMarkedBy(markedBy);

        return attendance;
    }

    public AttendanceResponseDTO toResponse(Attendance attendance) {

        Enrollment enrollment = attendance.getEnrollment();

        return new AttendanceResponseDTO(
                attendance.getId(),
                enrollment.getId(),
                enrollment.getStudent().getUser().getName(),
                enrollment.getCourse().getTitle(),
                attendance.getAttendanceDate(),
                attendance.getStatus(),
                attendance.getMarkedBy().getName());
    }
}