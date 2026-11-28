package com.studentmanagementsystem.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.studentmanagementsystem.dto.enrollment.EnrollmentRequestDTO;
import com.studentmanagementsystem.dto.enrollment.EnrollmentResponseDTO;
import com.studentmanagementsystem.dto.enrollment.EnrollmentStatusUpdateDTO;
import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.Student;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.EnrollmentStatus;
import com.studentmanagementsystem.enums.RoleName;
import com.studentmanagementsystem.exception.DuplicateResourceException;
import com.studentmanagementsystem.mapper.EnrollmentMapper;
import com.studentmanagementsystem.repository.EnrollmentRepository;
import com.studentmanagementsystem.security.EnrollmentAccessService;
import com.studentmanagementsystem.security.UserAccessService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentMapper enrollmentMapper;
    private final UserAccessService userAccessService;
    private final EnrollmentAccessService enrollmentAccessService;
    private final EntityLookupService entityLookupService;


     @Transactional
     public EnrollmentResponseDTO createEnrollment(
               EnrollmentRequestDTO request, String email) {

         userAccessService.requireRole(email, RoleName.ADMIN);

            Student student = entityLookupService.findStudent(request.getStudentId());

             Course course = entityLookupService.findCourse(request.getCourseId());

            if (!course.isActive()) {
                 throw new IllegalStateException(
                      "Cannot enroll in an inactive course");
    }

              if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
                  throw new DuplicateResourceException(
                         "Student is already enrolled");
         }

              Enrollment enrollment = enrollmentMapper.toEntity(
                       student, course, LocalDate.now(), EnrollmentStatus.ACTIVE);

             return enrollmentMapper.toResponse(
                      enrollmentRepository.save(enrollment));
  }

    @Transactional(readOnly = true)
    public List<EnrollmentResponseDTO> getAllEnrollments(String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);

        return enrollmentRepository.findAll()
                .stream().map(enrollmentMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public EnrollmentResponseDTO getEnrollmentById(Long id, String email) {

        User user = userAccessService.findUserByEmail(email);
        Enrollment enrollment = entityLookupService.findEnrollment(id);

        enrollmentAccessService.checkViewAccess(enrollment, user);

        return enrollmentMapper.toResponse(enrollment);
    }

    @Transactional(readOnly = true)
    public List<EnrollmentResponseDTO> getCurrentStudentEnrollments(
            String email) {

        userAccessService.requireRole(email, RoleName.STUDENT);

        Student student = entityLookupService.findStudentByEmail(email);
        return enrollmentRepository.findByStudent_Id(student.getId())
                .stream().map(enrollmentMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<EnrollmentResponseDTO> getCourseEnrollments(
            Long courseId, String email) {

        User user = userAccessService.findUserByEmail(email);
        Course course = entityLookupService.findCourse(courseId);

        if (user.getRole() != RoleName.ADMIN
                && !(user.getRole() == RoleName.TEACHER
                && enrollmentAccessService.isAssignedTeacherToCourse(
                        course, email))) {

            throw new AccessDeniedException(
                    "You cannot view these enrollments");
        }

        return enrollmentRepository.findByCourse_Id(courseId)
                .stream().map(enrollmentMapper::toResponse).toList();
    }

    @Transactional
    public EnrollmentResponseDTO updateEnrollmentStatus(
            Long id, EnrollmentStatusUpdateDTO request, String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);

        Enrollment enrollment = entityLookupService.findEnrollment(id);
        enrollment.setStatus(request.getStatus());

        return enrollmentMapper.toResponse(enrollment);
    }
}