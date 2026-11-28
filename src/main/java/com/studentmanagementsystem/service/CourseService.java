package com.studentmanagementsystem.service;

import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.studentmanagementsystem.dto.course.CourseRequestDTO;
import com.studentmanagementsystem.dto.course.CourseResponseDTO;
import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Student;
import com.studentmanagementsystem.entity.Teacher;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;
import com.studentmanagementsystem.exception.DuplicateResourceException;
import com.studentmanagementsystem.mapper.CourseMapper;
import com.studentmanagementsystem.repository.CourseRepository;
import com.studentmanagementsystem.repository.EnrollmentRepository;
import com.studentmanagementsystem.security.EnrollmentAccessService;
import com.studentmanagementsystem.security.UserAccessService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CourseService {

	    private final CourseRepository courseRepository;
	    private final EnrollmentRepository enrollmentRepository;
	    private final CourseMapper courseMapper;
	    private final UserAccessService userAccessService;
	    private final EnrollmentAccessService enrollmentAccessService;
	    private final EntityLookupService entityLookupService;

    @Transactional
    public CourseResponseDTO createCourse(
            CourseRequestDTO request, String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);

        if (courseRepository.existsByCourseCode(request.getCourseCode())) {
            throw new DuplicateResourceException(
                    "Course code already exists");
        }

        Teacher teacher = entityLookupService.findTeacher(request.getTeacherId());
        Course course = courseMapper.toEntity(request, teacher);

        return courseMapper.toResponse(courseRepository.save(course));
    }

    @Transactional(readOnly = true)
    public List<CourseResponseDTO> getAllCourses(String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);

        return courseRepository.findAll()
                .stream().map(courseMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<CourseResponseDTO> getAvailableCourses(String email) {

        userAccessService.requireRole(email, RoleName.STUDENT);

        return courseRepository.findByActiveTrue()
                .stream().map(courseMapper::toResponse).toList();
    }

@Transactional(readOnly = true)
public CourseResponseDTO getCourseById(Long id, String email) {

    User user = userAccessService.findUserByEmail(email);
    Course course = entityLookupService.findCourse(id);

    if (user.getRole() == RoleName.ADMIN) {
        return courseMapper.toResponse(course);
    }

    if (user.getRole() == RoleName.TEACHER
            && enrollmentAccessService.isAssignedTeacherToCourse(
                    course, email)) {
        return courseMapper.toResponse(course);
    }

    if (user.getRole()==RoleName.STUDENT) {
		
    	 Student student =
                 entityLookupService.findStudentByEmail(email);
    	 if (enrollmentRepository.existsByStudentAndCourse(
    	            student, course)) {
    		 return courseMapper.toResponse(course);
    		}
	}

    throw new AccessDeniedException(
            "You cannot access this course");
}

    @Transactional(readOnly = true)
    public List<CourseResponseDTO> getCurrentTeacherCourses(String email) {

        userAccessService.requireRole(email, RoleName.TEACHER);

        Teacher teacher = entityLookupService.findTeacherByEmail(email);

        return courseRepository.findByTeacherId(teacher.getId())
                .stream().map(courseMapper::toResponse).toList();
    }

    @Transactional
    public CourseResponseDTO updateCourse(
            Long id, CourseRequestDTO request, String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);

        Course course = entityLookupService.findCourse(id);

        courseRepository.findByCourseCode(request.getCourseCode())
                .ifPresent(existing -> {
                    if (!existing.getId().equals(id)) {
                        throw new DuplicateResourceException(
                                "Course code already exists");
                    }
                });

        Teacher teacher = entityLookupService.findTeacher(request.getTeacherId());
        courseMapper.updateEntity(course, request, teacher);

        return courseMapper.toResponse(course);
    }

    @Transactional
    public CourseResponseDTO updateCourseStatus(
            Long id, boolean active, String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);

        Course course = entityLookupService.findCourse(id);
        course.setActive(active);

        return courseMapper.toResponse(course);
    }

   }