package com.studentmanagementsystem.service;

import java.time.Year;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.studentmanagementsystem.dto.student.StudentRequestDTO;
import com.studentmanagementsystem.dto.student.StudentResponseDTO;
import com.studentmanagementsystem.entity.Student;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;
import com.studentmanagementsystem.exception.DuplicateResourceException;
import com.studentmanagementsystem.mapper.StudentMapper;
import com.studentmanagementsystem.repository.EnrollmentRepository;
import com.studentmanagementsystem.repository.StudentRepository;
import com.studentmanagementsystem.security.UserAccessService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final StudentMapper studentMapper;
    private final UserAccessService userAccessService;
    private final EntityLookupService entityLookupService;

    @Transactional
    public StudentResponseDTO createStudent(
            String email, StudentRequestDTO request) {

        User user = userAccessService.requireRole(email, RoleName.STUDENT);

        if (studentRepository.findByUserEmail(email).isPresent()) {
            throw new DuplicateResourceException(
                    "Student profile already exists");
        }

        String studentNumber = "STU-" + Year.now().getValue()
                + "-" + String.format("%04d", user.getId());

        Student student = studentMapper.toEntity(
                request, user, studentNumber);

        return studentMapper.toResponse(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getAllStudents(String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);

        return studentRepository.findAll()
                .stream().map(studentMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public StudentResponseDTO getStudentById(Long id, String email) {

        User requester = userAccessService.findUserByEmail(email);
        Student student = entityLookupService.findStudent(id);

        if (requester.getRole() != RoleName.ADMIN
                && !(requester.getRole() == RoleName.STUDENT
                && student.getUser().getEmail().equals(email))) {

            throw new AccessDeniedException(
                    "You cannot access this student profile");
        }

        return studentMapper.toResponse(student);
    }

    @Transactional(readOnly = true)
    public StudentResponseDTO getCurrentStudent(String email) {

        userAccessService.requireRole(email, RoleName.STUDENT);

        Student student = entityLookupService.findStudentByEmail(email);

        return studentMapper.toResponse(student);
    }

    @Transactional
    public StudentResponseDTO updateStudent(
            Long id, StudentRequestDTO request, String email) {

        User requester = userAccessService.findUserByEmail(email);
        Student student = entityLookupService.findStudent(id);

        if (requester.getRole() != RoleName.ADMIN
                && !(requester.getRole() == RoleName.STUDENT
                && student.getUser().getEmail().equals(email))) {

            throw new AccessDeniedException(
                    "You cannot update this student profile");
        }

        studentMapper.updateEntity(student, request);

        return studentMapper.toResponse(student);
    }

    @Transactional
    public void deleteStudent(Long id, String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);

        Student student = entityLookupService.findStudent(id);

        if (!enrollmentRepository.findByStudent_Id(id).isEmpty()) {
            throw new IllegalStateException(
                    "Cannot delete student because enrollment history exists");
        }

        studentRepository.delete(student);
    }

}