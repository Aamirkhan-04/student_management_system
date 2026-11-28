package com.studentmanagementsystem.exception;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class ErrorResponse {

	
	private final int status;
    
	private final String message;
    
	private final LocalDateTime timestamp;

   
}