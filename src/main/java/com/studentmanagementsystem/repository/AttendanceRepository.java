package com.studentmanagementsystem.repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.studentmanagementsystem.entity.Attendance;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

    @EntityGraph(attributePaths = {
            "enrollment.student.user",
            "enrollment.course",
            "markedBy"
    })
    List<Attendance> findByEnrollment_Id(Long enrollmentId);

    @EntityGraph(attributePaths = {
            "enrollment.student.user",
            "enrollment.course",
            "markedBy"
    })
    List<Attendance> findByEnrollment_Student_Id(Long studentId);

    @EntityGraph(attributePaths = {
            "enrollment.student.user",
            "enrollment.course",
            "markedBy"
    })
    List<Attendance> findByEnrollment_Course_Id(Long courseId);

    @EntityGraph(attributePaths = {
            "enrollment.student.user",
            "enrollment.course",
            "markedBy"
    })
    List<Attendance> findByEnrollment_Course_IdAndAttendanceDate(
            Long courseId, LocalDate attendanceDate);

    boolean existsByEnrollment_IdAndAttendanceDate(
            Long enrollmentId, LocalDate attendanceDate);

    boolean existsByEnrollment_IdInAndAttendanceDate(
            Collection<Long> enrollmentIds, LocalDate attendanceDate);

    boolean existsByMarkedBy_Id(Long userId);
}