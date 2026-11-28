package com.studentmanagementsystem.security;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;
import com.studentmanagementsystem.repository.UserRepo;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserAccessService {

    private final UserRepo userRepo;

    public User findUserByEmail(String email) {

        return userRepo.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException(
                        "User not found: " + email));
    }

    public User requireRole(String email, RoleName role) {

        User user = findUserByEmail(email);

        if (user.getRole() != role) {
            throw new AccessDeniedException(
                    "You are not allowed to perform this action");
        }

        return user;
    }
}