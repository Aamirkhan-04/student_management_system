
package com.studentmanagementsystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.studentmanagementsystem.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    @EntityGraph(attributePaths = "user")
    Optional<Teacher> findByUserEmail(String email);

    @Override
    @EntityGraph(attributePaths = "user")
    List<Teacher> findAll();

    @Override
    @EntityGraph(attributePaths = "user")
    Optional<Teacher> findById(Long id);
}
