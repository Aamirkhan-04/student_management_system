
package com.studentmanagementsystem.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.Student;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentAndCourse(Student student, Course course);

    @Override
    @EntityGraph(attributePaths = {"student.user", "course.teacher.user"})
    List<Enrollment> findAll();

    @Override
    @EntityGraph(attributePaths = {"student.user", "course.teacher.user"})
    Optional<Enrollment> findById(Long id);

    @EntityGraph(attributePaths = {"student.user", "course.teacher.user"})
    List<Enrollment> findByStudent_Id(Long studentId);

    @EntityGraph(attributePaths = {"student.user", "course.teacher.user"})
    List<Enrollment> findByCourse_Id(Long courseId);
    
    @EntityGraph(attributePaths = {
            "student.user",
            "course.teacher.user"
    })
    @Query("SELECT e FROM Enrollment e WHERE e.id IN :ids")
    List<Enrollment> findAllWithDetailsByIdIn(
            @Param("ids") Collection<Long> ids);
    
}
