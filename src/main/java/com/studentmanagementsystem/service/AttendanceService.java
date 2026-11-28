package com.studentmanagementsystem.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.studentmanagementsystem.dto.attendence.AttendanceRequestDTO;
import com.studentmanagementsystem.dto.attendence.AttendanceResponseDTO;
import com.studentmanagementsystem.dto.attendence.AttendanceUpdateDTO;
import com.studentmanagementsystem.dto.attendence.BulkAttendanceRequestDTO;
import com.studentmanagementsystem.entity.Attendance;
import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.Student;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;
import com.studentmanagementsystem.mapper.AttendanceMapper;
import com.studentmanagementsystem.repository.AttendanceRepository;
import com.studentmanagementsystem.security.EnrollmentAccessService;
import com.studentmanagementsystem.security.UserAccessService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AttendanceService {

	    private final AttendanceRepository attendanceRepository;
	    private final AttendanceMapper attendanceMapper;
	    private final UserAccessService userAccessService;
	    private final EnrollmentAccessService enrollmentAccessService;
	    private final AttendanceValidator attendanceValidator;
	    private final EntityLookupService entityLookupService;

    @Transactional
    public AttendanceResponseDTO markAttendance(
            AttendanceRequestDTO request, String email) {

        User user = userAccessService.findUserByEmail(email);
        Enrollment enrollment =entityLookupService.findEnrollment(
        		             request.getEnrollmentId());

        enrollmentAccessService.checkManageAccess(enrollment, user);

       attendanceValidator.checkDuplicateAttendance(enrollment.getId(), 
    		   request.getAttendanceDate());

        Attendance attendance = attendanceMapper.toEntity(
                request, enrollment, user);

        return attendanceMapper.toResponse(
                attendanceRepository.save(attendance));
    }

    @Transactional
    public List<AttendanceResponseDTO> markBulkAttendance(
    		BulkAttendanceRequestDTO request, String email){
    	
    	User user = userAccessService.findUserByEmail(email);
    	Course course = entityLookupService.findCourse(request.getCourseId());
    	
    	Map<Long, Enrollment> enrollments  = 
    			attendanceValidator.validateBulkEnrollments(
    			      request, course, user);
    	
    	attendanceValidator.checkBulkDuplicateAttendance(
    			enrollments.keySet(), request.getAttendanceDate());
    	List<Attendance> attendances = new ArrayList<>();
    	 
    	request.getRecords().forEach(record -> {
    		Attendance attendance = attendanceMapper.toEntity(
    				request.getAttendanceDate(),
    				record.getStatus(),
    				enrollments.get(record.getEnrollmentId()),
    				user);
    		attendances.add(attendance);
    	});
    	
    	return attendanceRepository.saveAll(attendances)
                .stream()
                .map(attendanceMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AttendanceResponseDTO> getEnrollmentAttendance(
            Long enrollmentId, String email) {

        User user = userAccessService.findUserByEmail(email);
        Enrollment enrollment = entityLookupService.findEnrollment(enrollmentId);

        enrollmentAccessService.checkViewAccess(enrollment, user);

        return attendanceRepository.findByEnrollment_Id(enrollmentId)
                .stream()
                .map(attendanceMapper::toResponse)
                .toList();
    }
    
    @Transactional(readOnly = true)
    public List<AttendanceResponseDTO> getCurrentStudentAttendance(
            String email) {
    	
    	userAccessService.requireRole(email, RoleName.STUDENT);
    	Student student = entityLookupService.findStudentByEmail(email);
    	
    	return attendanceRepository.findByEnrollment_Student_Id(
                      student.getId())
    			     .stream()
    			     .map(attendanceMapper::toResponse)
                     .toList();
    }
    
    @Transactional(readOnly = true)
    public List<AttendanceResponseDTO> getCourseAttendance(
    		Long courseId, LocalDate attendanceDate, String email){
    	
    	User user = userAccessService.findUserByEmail(email);
    	
    	Course course = entityLookupService.findCourse(courseId);
    	if (user.getRole() != RoleName.ADMIN
                && !(user.getRole() == RoleName.TEACHER
                && enrollmentAccessService.isAssignedTeacherToCourse(
                        course, email))) {

            throw new AccessDeniedException(
                    "You cannot view attendance for this course");
        }
    	  List<Attendance> records;
    	  
    	  if (attendanceDate == null) {
              records = attendanceRepository
                      .findByEnrollment_Course_Id(courseId);
          } else {
              records = attendanceRepository
                      .findByEnrollment_Course_IdAndAttendanceDate(
                              courseId, attendanceDate);
          }
    	  return records.stream()
                  .map(attendanceMapper::toResponse)
                  .toList();
    }
    
    @Transactional
    public AttendanceResponseDTO updateAttendance(
            Long id, AttendanceUpdateDTO request, String email) {
    	
    	User user = userAccessService.findUserByEmail(email);
    	
    	Attendance attendance = entityLookupService.findAttendance(id);
    	
    	enrollmentAccessService.checkManageAccess(
    			attendance.getEnrollment(), user);
    	
    	attendance.setStatus(request.getStatus());
    	
    	return attendanceMapper.toResponse(attendance);
    }
}