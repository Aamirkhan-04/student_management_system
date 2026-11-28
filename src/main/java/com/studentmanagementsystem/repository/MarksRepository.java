
package com.studentmanagementsystem.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.studentmanagementsystem.entity.Marks;

public interface MarksRepository extends JpaRepository<Marks, Long> {

    @Override
    @EntityGraph(attributePaths = {
            "enrollment.student.user",
            "enrollment.course",
            "enteredBy"
    })
    Optional<Marks> findById(Long id);

    @EntityGraph(attributePaths = {
            "enrollment.student.user",
            "enrollment.course",
            "enteredBy"
    })
    List<Marks> findByEnrollment_Id(Long enrollmentId);

    @EntityGraph(attributePaths = {
            "enrollment.student.user",
            "enrollment.course",
            "enteredBy"
    })
    List<Marks> findByEnrollment_Student_Id(Long studentId);

    @EntityGraph(attributePaths = {
            "enrollment.student.user",
            "enrollment.course",
            "enteredBy"
    })
    List<Marks> findByEnrollment_Course_Id(Long courseId);

    boolean existsByEnrollment_IdAndAssessmentNameIgnoreCase(
            Long enrollmentId, String assessmentName);

    boolean existsByEnrollment_IdInAndAssessmentNameIgnoreCase(
            Collection<Long> enrollmentIds, String assessmentName);

    boolean existsByEnrollment_IdAndAssessmentNameIgnoreCaseAndIdNot(
            Long enrollmentId, String assessmentName, Long id);

    boolean existsByEnteredBy_Id(Long userId);
}
