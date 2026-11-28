package com.studentmanagementsystem.repository;

import java.util.Optional; 

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;

public interface UserRepo extends JpaRepository<User, Long>{

	Optional<User> findByEmail(String email);
	
	boolean existsByEmail(String email);
	
	Optional<User> findByRole(RoleName role);
}
