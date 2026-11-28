
package com.studentmanagementsystem.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.studentmanagementsystem.dto.attendence.AttendanceRecordDTO;
import com.studentmanagementsystem.dto.attendence.BulkAttendanceRequestDTO;
import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.exception.DuplicateResourceException;
import com.studentmanagementsystem.repository.AttendanceRepository;
import com.studentmanagementsystem.repository.EnrollmentRepository;
import com.studentmanagementsystem.security.EnrollmentAccessService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AttendanceValidator {

    private final AttendanceRepository attendanceRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentAccessService enrollmentAccessService;

    public void checkDuplicateAttendance(
            Long enrollmentId, LocalDate date) {

        if (attendanceRepository.existsByEnrollment_IdAndAttendanceDate(
                enrollmentId, date)) {

            throw new DuplicateResourceException(
                    "Attendance already marked for this date");
        }
    }

    public void checkBulkDuplicateAttendance(
            Set<Long> enrollmentIds, LocalDate date) {

        if (attendanceRepository.existsByEnrollment_IdInAndAttendanceDate(
                enrollmentIds, date)) {

            throw new DuplicateResourceException(
                    "Attendance already marked for one or more students");
        }
    }

    public Map<Long, Enrollment> validateBulkEnrollments(
            BulkAttendanceRequestDTO request,
            Course course,
            User user) {

        List<AttendanceRecordDTO> records = request.getRecords();

        if (records == null || records.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one attendance record is required");
        }

        Set<Long> enrollmentIds = records.stream()
                .map(AttendanceRecordDTO::getEnrollmentId)
                .collect(Collectors.toSet());

        if (enrollmentIds.size() != records.size()) {
            throw new DuplicateResourceException(
                    "Duplicate enrollment IDs in request");
        }

        List<Enrollment> enrollments =
                enrollmentRepository.findAllWithDetailsByIdIn(
                        enrollmentIds);

        if (enrollments.size() != enrollmentIds.size()) {
            throw new EntityNotFoundException(
                    "One or more enrollments not found");
        }

        if (enrollments.stream().anyMatch(
                enrollment -> !enrollment.getCourse().getId()
                        .equals(course.getId()))) {

            throw new IllegalArgumentException(
                    "All enrollments must belong to the requested course");
        }

        enrollmentAccessService.checkManageAccess(
                enrollments.get(0), user);

        return enrollments.stream().collect(
                Collectors.toMap(
                        Enrollment::getId,
                        enrollment -> enrollment));
    }
}
