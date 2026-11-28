package com.studentmanagementsystem.dto.auth;

import com.studentmanagementsystem.enums.RoleName;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponseDTO {

    private String token;
    private String tokenType;
	private Long userId;
	private String name;
	private String email;
	private RoleName role;
}
