package com.studentmanagementsystem.service;

import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.studentmanagementsystem.dto.teacher.TeacherRequestDTO;
import com.studentmanagementsystem.dto.teacher.TeacherResponseDTO;
import com.studentmanagementsystem.dto.teacher.TeacherUpdateRequestDTO;
import com.studentmanagementsystem.entity.Teacher;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;
import com.studentmanagementsystem.exception.DuplicateResourceException;
import com.studentmanagementsystem.mapper.TeacherMapper;
import com.studentmanagementsystem.repository.AttendanceRepository;
import com.studentmanagementsystem.repository.CourseRepository;
import com.studentmanagementsystem.repository.MarksRepository;
import com.studentmanagementsystem.repository.TeacherRepository;
import com.studentmanagementsystem.repository.UserRepo;
import com.studentmanagementsystem.security.UserAccessService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TeacherService {

	private final TeacherRepository teacherRepository;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final TeacherMapper teacherMapper;
    private final UserAccessService userAccessService;
    private final CourseRepository courseRepository;
    private final AttendanceRepository attendanceRepository;
    private final MarksRepository marksRepository;
    private final EntityLookupService entityLookupService;

    // ADMIN: Create teacher
    @Transactional
    public TeacherResponseDTO createTeacher(
            TeacherRequestDTO request, String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);

        if (userRepo.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(RoleName.TEACHER);
        
        user = userRepo.save(user);
        
        String employeeNumber = String.format(
                "EMP-%d-%04d",
                java.time.LocalDate.now().getYear(),
                user.getId());

        Teacher teacher = teacherMapper.toEntity(
                request, user,employeeNumber);

        return teacherMapper.toResponse(
                teacherRepository.save(teacher));
    }

    // ADMIN: Get all teachers
    @Transactional(readOnly = true)
    public List<TeacherResponseDTO> getAllTeachers(String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);

        return teacherRepository.findAll()
                .stream()
                .map(teacherMapper::toResponse)
                .toList();
    }

    // ADMIN: Any teacher | TEACHER: Own profile
    @Transactional(readOnly = true)
    public TeacherResponseDTO getTeacherById(Long id, String email) {

        User requester = userAccessService.findUserByEmail(email);
        Teacher teacher = entityLookupService.findTeacher(id);

        if (requester.getRole() != RoleName.ADMIN
                && !(requester.getRole() == RoleName.TEACHER
                && teacher.getUser().getEmail().equals(email))) {

            throw new AccessDeniedException(
                    "You cannot access this teacher profile");
        }

        return teacherMapper.toResponse(teacher);
    }

    @Transactional(readOnly = true)
    public TeacherResponseDTO getCurrentTeacher(String email) {

        userAccessService.requireRole(email, RoleName.TEACHER);

        Teacher teacher = entityLookupService.findTeacherByEmail(email);

        return teacherMapper.toResponse(teacher);
    }

    @Transactional
    public TeacherResponseDTO updateTeacher(
            Long id, TeacherUpdateRequestDTO request, String email) {

        userAccessService.requireRole(email, RoleName.ADMIN);
       
        Teacher teacher = entityLookupService.findTeacher(id);

        if (!teacher.getUser().getEmail().equals(request.getEmail())
                && userRepo.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException("Email already exists");
        }

        teacherMapper.updateEntity(teacher, request);

        return teacherMapper.toResponse(teacher);
    }
    
    @Transactional
    public void deleteTeacher(Long id,String email) {
    	
    	userAccessService.requireRole(email, RoleName.ADMIN);
    	
    	Teacher teacher = entityLookupService.findTeacher(id);
    	  
    	User user = teacher.getUser();
    	
    	if (courseRepository.existsByTeacher_Id(teacher.getId())
    			|| attendanceRepository.existsByMarkedBy_Id(user.getId())
    		    ||marksRepository.existsByEnteredBy_Id(user.getId())) {
			
    		throw new IllegalStateException(
    				"Cannot delete teacher because related records exist");
		}
    	
    	teacherRepository.delete(teacher);
    }
}