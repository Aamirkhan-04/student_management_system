package com.studentmanagementsystem.mapper;

import org.springframework.stereotype.Component;

import com.studentmanagementsystem.dto.student.StudentRequestDTO;
import com.studentmanagementsystem.dto.student.StudentResponseDTO;
import com.studentmanagementsystem.entity.Student;
import com.studentmanagementsystem.entity.User;

@Component
public class StudentMapper {

    public Student toEntity(
            StudentRequestDTO request, User user, String studentNumber) {

        Student student = new Student();

        student.setUser(user);
        student.setStudentNumber(studentNumber);
        student.setDateOfBirth(request.getDateOfBirth());
        student.setPhone(request.getPhone());
        student.setAddress(request.getAddress());
        student.setAdmissionDate(request.getAdmissionDate());

        return student;
    }

    public void updateEntity(Student student, StudentRequestDTO request) {

        student.setDateOfBirth(request.getDateOfBirth());
        student.setPhone(request.getPhone());
        student.setAddress(request.getAddress());
        student.setAdmissionDate(request.getAdmissionDate());
    }

    public StudentResponseDTO toResponse(Student student) {

        User user = student.getUser();

        return new StudentResponseDTO(
                student.getId(),
                user.getId(),
                user.getName(),
                user.getEmail(),
                student.getStudentNumber(),
                student.getDateOfBirth(),
                student.getPhone(),
                student.getAddress(),
                student.getAdmissionDate()
        );
    }
}