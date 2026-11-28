
package com.studentmanagementsystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.studentmanagementsystem.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<Course> findByCourseCode(String courseCode);

    boolean existsByCourseCode(String courseCode);

    boolean existsByTeacher_Id(Long teacherId);
    
    @Override
    @EntityGraph(attributePaths = "teacher.user")
    List<Course> findAll();

    @Override
    @EntityGraph(attributePaths = "teacher.user")
    Optional<Course> findById(Long id);

    @EntityGraph(attributePaths = "teacher.user")
    List<Course> findByTeacherId(Long teacherId);

    @EntityGraph(attributePaths = "teacher.user")
    List<Course> findByActiveTrue();
}
