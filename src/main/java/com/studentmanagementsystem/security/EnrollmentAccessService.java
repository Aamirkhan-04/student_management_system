package com.studentmanagementsystem.security;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.studentmanagementsystem.entity.Course;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;

@Service
public class EnrollmentAccessService {

    public boolean isAssignedTeacher(Enrollment enrollment, String email) {

        return enrollment.getCourse().getTeacher()
                .getUser().getEmail().equals(email);
    }

    // ADMIN and assigned TEACHER can manage
    public void checkManageAccess(Enrollment enrollment, User user) {

        if (user.getRole() != RoleName.ADMIN
                && !(user.getRole() == RoleName.TEACHER
                && isAssignedTeacher(enrollment, user.getEmail()))) {

            throw new AccessDeniedException(
                    "You are not allowed to manage this enrollment");
        }
    }

    // ADMIN, assigned TEACHER and own STUDENT can view
    public void checkViewAccess(Enrollment enrollment, User user) {

        boolean allowed = user.getRole() == RoleName.ADMIN
                || (user.getRole() == RoleName.TEACHER
                && isAssignedTeacher(enrollment, user.getEmail()))
                || (user.getRole() == RoleName.STUDENT
                && enrollment.getStudent().getUser().getEmail()
                        .equals(user.getEmail()));

        if (!allowed) {
            throw new AccessDeniedException(
                    "You are not allowed to view this enrollment");
        }
    }
    
    public boolean isAssignedTeacherToCourse(Course course, String email) {

        return course.getTeacher().getUser().getEmail().equals(email);
    }
}