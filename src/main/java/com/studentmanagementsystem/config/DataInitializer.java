package com.studentmanagementsystem.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.studentmanagementsystem.entity.User;
import com.studentmanagementsystem.enums.RoleName;
import com.studentmanagementsystem.repository.UserRepo;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner{

	private final UserRepo userRepo;
	private final PasswordEncoder passwordEncoder;
	
	@Value("${app.admin.username}")
	private String adminUsername;
	@Value("${app.admin.email}")
	private String adminEmail;
	@Value("${app.admin.password}")
	private String adminPassword;
	@Override
	
	public void run(String... args) throws Exception {
	
		 createAdminIfNotExists();
		
	}
	
	private void  createAdminIfNotExists(){
		
		if (userRepo.findByEmail(adminEmail).isPresent()) {
			return;
		}
		
		User admin=new User();
		
		admin.setName(adminUsername);
		admin.setEmail(adminEmail);
		admin.setPassword(passwordEncoder.encode(adminPassword));
		admin.setRole(RoleName.ADMIN);
		
		userRepo.save(admin);
	}
}
