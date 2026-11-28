package com.studentmanagementsystem.mapper;

import org.springframework.stereotype.Component;

import com.studentmanagementsystem.dto.course.CourseRequestDTO;
import com.studentmanagementsystem.dto.course.CourseResponseDTO;
import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Teacher;

@Component
public class CourseMapper {

	public Course toEntity(CourseRequestDTO request, Teacher teacher) {
		
		 Course course = new Course();
        course.setCourseCode(request.getCourseCode());
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setTeacher(teacher);
        
        return course;
	}
	
	public void updateEntity(Course course,
			CourseRequestDTO request , Teacher teacher) {
		
		course.setCourseCode(request.getCourseCode());
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setTeacher(teacher);
	}
	
	public CourseResponseDTO toResponse(Course course) {
		
		return new CourseResponseDTO(
                course.getId(),
                course.getCourseCode(),
                course.getTitle(),
                course.getDescription(),
                course.getTeacher().getId(),
                course.getTeacher().getUser().getName(),
                course.isActive()
        );
	}
}
