
package com.studentmanagementsystem.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.studentmanagementsystem.entity.Attendance;
import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.Marks;
import com.studentmanagementsystem.entity.Student;
import com.studentmanagementsystem.entity.Teacher;
import com.studentmanagementsystem.repository.AttendanceRepository;
import com.studentmanagementsystem.repository.CourseRepository;
import com.studentmanagementsystem.repository.EnrollmentRepository;
import com.studentmanagementsystem.repository.MarksRepository;
import com.studentmanagementsystem.repository.StudentRepository;
import com.studentmanagementsystem.repository.TeacherRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EntityLookupService {

    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final AttendanceRepository attendanceRepository;
    private final MarksRepository marksRepository;

    public Course findCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Course not found: " + id));
    }

    public Enrollment findEnrollment(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Enrollment not found: " + id));
    }

    public Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Student profile not found: " + id));
    }

    public Student findStudentByEmail(String email) {
        return studentRepository.findByUserEmail(email)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Student profile not found: " + email));
    }

    public Teacher findTeacher(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Teacher not found: " + id));
    }

    public Teacher findTeacherByEmail(String email) {
        return teacherRepository.findByUserEmail(email)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Teacher profile not found: " + email));
    }

    public Attendance findAttendance(Long id) {
        return attendanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Attendance not found: " + id));
    }

    public Marks findMarks(Long id) {
        return marksRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Marks not found: " + id));
    }
}
