package com.studentmanagementsystem.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.studentmanagementsystem.dto.marks.BulkMarksRequestDTO;
import com.studentmanagementsystem.dto.marks.MarksRecordDTO;
import com.studentmanagementsystem.dto.marks.MarksRequestDTO;
import com.studentmanagementsystem.dto.marks.MarksResponseDTO;
import com.studentmanagementsystem.dto.marks.MarksUpdateDTO;
import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.Marks;
import com.studentmanagementsystem.entity.Student;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;
import com.studentmanagementsystem.mapper.MarksMapper;
import com.studentmanagementsystem.repository.MarksRepository;
import com.studentmanagementsystem.security.EnrollmentAccessService;
import com.studentmanagementsystem.security.UserAccessService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MarksService {

	    private final MarksRepository marksRepository;
	    private final MarksMapper marksMapper;
	    private final UserAccessService userAccessService;
	    private final EnrollmentAccessService enrollmentAccessService;
	    private final MarksValidator marksValidator;
	    private final EntityLookupService entityLookupService;

    @Transactional
    public MarksResponseDTO createMarks(
            MarksRequestDTO request, String email) {

        User user = userAccessService.findUserByEmail(email);
        Enrollment enrollment = entityLookupService.findEnrollment(request.getEnrollmentId());

        marksValidator.checkTeacherAccess(enrollment, user, email);
        
        marksValidator.validateMarks(request.getMaxMarks(), request.getObtainedMarks());
       
        marksValidator.checkDuplicateAssessment(enrollment.getId(),
        		request.getAssessmentName());

        Marks marks = marksMapper.toEntity(request, enrollment, user);

        return marksMapper.toResponse(marksRepository.save(marks));
    }

    @Transactional
    public List<MarksResponseDTO> createBulkMarks(
            BulkMarksRequestDTO request, String email) {
    	
    	User user = userAccessService.findUserByEmail(email);
    	Course course = entityLookupService.findCourse(request.getCourseId());
    	
    	Map<Long, Enrollment> enrollments =
                 marksValidator.validateBulkEnrollments(
                         request, course, user, email);
    	
    	for(MarksRecordDTO record:request.getRecords()) {
    		marksValidator.validateMarks(request.getMaxMarks(),
    				record.getObtainedMarks());
    	}
    	marksValidator.checkBulkDuplicateAssessments(enrollments.keySet(), 
    			request.getAssessmentName());
    	
    	List<Marks> marksList = new ArrayList<>();

        for (MarksRecordDTO record : request.getRecords()) {

            Enrollment enrollment = enrollments.get(
                    record.getEnrollmentId());

            Marks marks = marksMapper.toEntity(
                    request.getAssessmentName(),
                    request.getMaxMarks(),
                    record.getObtainedMarks(),enrollment,user);

            marksList.add(marks);
        }

        return marksMapper.toResponseList(
                marksRepository.saveAll(marksList));
    }
    
    @Transactional(readOnly = true)
    public List<MarksResponseDTO> getCurrentStudentMarks(String email) {
    	userAccessService.requireRole(email, RoleName.STUDENT);
    	
    	Student student = entityLookupService.findStudentByEmail(email);
    	
    	return marksMapper.toResponseList(
                         marksRepository.findByEnrollment_Student_Id(
                        		 student.getId()));
    }
    
    @Transactional(readOnly = true)
    public List<MarksResponseDTO> getEnrollmentMarks(Long enrollmentId,String email){
    	
    	User user = userAccessService.findUserByEmail(email);
    	Enrollment enrollment = entityLookupService.findEnrollment(enrollmentId);
    	
    	enrollmentAccessService.checkViewAccess(enrollment, user);
    	
    	return marksMapper.toResponseList(
    			marksRepository.findByEnrollment_Id(enrollmentId));
    	
    }
    
    @Transactional(readOnly = true)
    public List<MarksResponseDTO> getCourseMarks(
            Long courseId, String email) {
			
    	User user = userAccessService.findUserByEmail(email);
    	Course course = entityLookupService.findCourse(courseId);
    	marksValidator.checkCourseViewAccess(course, user, email);
    	
    	return marksMapper.toResponseList(
                marksRepository.findByEnrollment_Course_Id(courseId));
    	
    }

    @Transactional
    public MarksResponseDTO updateMarks(
            Long id, MarksUpdateDTO request, String email) {

        User user = userAccessService.findUserByEmail(email);
        Marks marks = entityLookupService.findMarks(id);

        Enrollment enrollment = marks.getEnrollment();

        marksValidator.checkTeacherAccess(enrollment, user, email);
        
        marksValidator.validateMarks(request.getMaxMarks(),
        		request.getObtainedMarks());
        
        marksValidator.checkDuplicateAssessmentForUpdate(
                enrollment.getId(),
                request.getAssessmentName(),
                marks.getId());
        
        marksMapper.updateEntity(marks, request);

        return marksMapper.toResponse(marks);
    }
}