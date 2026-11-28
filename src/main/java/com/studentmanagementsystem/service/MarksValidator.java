
package com.studentmanagementsystem.service;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

import com.studentmanagementsystem.dto.marks.BulkMarksRequestDTO;
import com.studentmanagementsystem.dto.marks.MarksRecordDTO;
import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;
import com.studentmanagementsystem.exception.DuplicateResourceException;
import com.studentmanagementsystem.repository.EnrollmentRepository;
import com.studentmanagementsystem.repository.MarksRepository;
import com.studentmanagementsystem.security.EnrollmentAccessService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class MarksValidator {

    private final MarksRepository marksRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentAccessService enrollmentAccessService;

    public void checkTeacherAccess(
            Enrollment enrollment, User user, String email) {

        if (user.getRole() != RoleName.TEACHER
                || !enrollmentAccessService.isAssignedTeacher(
                        enrollment, email)) {

            throw new AccessDeniedException(
                    "Only the assigned teacher can manage marks");
        }
    }

    public void checkCourseViewAccess(
            Course course, User user, String email) {

        if (user.getRole() == RoleName.ADMIN) {
            return;
        }

        if (user.getRole() == RoleName.TEACHER
                && enrollmentAccessService.isAssignedTeacherToCourse(
                        course, email)) {
            return;
        }

        throw new AccessDeniedException(
                "You cannot view marks of this course");
    }

    // Cross-field business validation only
    public void validateMarks(
            Double maxMarks, Double obtainedMarks) {

        if (obtainedMarks > maxMarks) {
            throw new IllegalArgumentException(
                    "Obtained marks cannot exceed maximum marks");
        }
    }

    public void checkDuplicateAssessment(
            Long enrollmentId, String assessmentName) {

        if (marksRepository
                .existsByEnrollment_IdAndAssessmentNameIgnoreCase(
                        enrollmentId, assessmentName)) {

            throw new DuplicateResourceException(
                    "This assessment already exists for this enrollment");
        }
    }

    public void checkBulkDuplicateAssessments(
            Set<Long> enrollmentIds, String assessmentName) {

        if (marksRepository
                .existsByEnrollment_IdInAndAssessmentNameIgnoreCase(
                        enrollmentIds, assessmentName)) {

            throw new DuplicateResourceException(
                    "This assessment already exists for one or more enrollments");
        }
    }

    public void checkDuplicateAssessmentForUpdate(
            Long enrollmentId, String assessmentName, Long id) {

        if (marksRepository
                .existsByEnrollment_IdAndAssessmentNameIgnoreCaseAndIdNot(
                        enrollmentId, assessmentName, id)) {

            throw new DuplicateResourceException(
                    "This assessment already exists for this enrollment");
        }
    }

    public Map<Long, Enrollment> validateBulkEnrollments(BulkMarksRequestDTO request, 
    		Course course,User user,String email) {

        List<MarksRecordDTO> records = request.getRecords();
       
        if (records == null || records.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one marks record is required");
        }
        Set<Long> ids = records.stream()
                .map(MarksRecordDTO::getEnrollmentId)
                .collect(Collectors.toSet());

        if (ids.size() != records.size()) {
            throw new DuplicateResourceException(
                    "Duplicate enrollment IDs in request");
        }

        List<Enrollment> enrollments =
                enrollmentRepository.findAllWithDetailsByIdIn(ids);

        if (enrollments.size() != ids.size()) {
            throw new EntityNotFoundException(
                    "One or more enrollments not found");
        }

        Map<Long, Enrollment> enrollmentMap = enrollments.stream()
                .collect(Collectors.toMap(
                        Enrollment::getId, enrollment -> enrollment));

        if (enrollments.stream().anyMatch(
                enrollment -> !enrollment.getCourse().getId()
                        .equals(course.getId()))) {

            throw new IllegalArgumentException(
                    "All enrollments must belong to the requested course");
        }

        checkTeacherAccess(enrollments.get(0), user, email);

        return enrollmentMap;
    }
}
