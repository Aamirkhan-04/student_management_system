package com.studentmanagementsystem.mapper;

import org.springframework.stereotype.Component;

import com.studentmanagementsystem.dto.teacher.TeacherRequestDTO;
import com.studentmanagementsystem.dto.teacher.TeacherResponseDTO;
import com.studentmanagementsystem.dto.teacher.TeacherUpdateRequestDTO;
import com.studentmanagementsystem.entity.Teacher;
import com.studentmanagementsystem.entity.User;

@Component
public class TeacherMapper {

	public Teacher toEntity(
	        TeacherRequestDTO request, User user, String employeeNumber) {

	    Teacher teacher = new Teacher();
	    teacher.setUser(user);
	    teacher.setEmployeeNumber(employeeNumber);
	    teacher.setDepartment(request.getDepartment());
	    teacher.setPhone(request.getPhone());
	    return teacher;
	}
	
	public void updateEntity(
            Teacher teacher, TeacherUpdateRequestDTO request) {
		
		teacher.getUser().setName(request.getName());
		teacher.getUser().setEmail(request.getEmail());
	      teacher.setDepartment(request.getDepartment());
	      teacher.setPhone(request.getPhone());
	}
	
	 public TeacherResponseDTO toResponse(Teacher teacher) {

	        User user = teacher.getUser();

	        return new TeacherResponseDTO(
	                teacher.getId(),
	                user.getId(),
	                user.getName(),
	                user.getEmail(),
	                teacher.getEmployeeNumber(),
	                teacher.getDepartment(),
	                teacher.getPhone()
	        );
}
}