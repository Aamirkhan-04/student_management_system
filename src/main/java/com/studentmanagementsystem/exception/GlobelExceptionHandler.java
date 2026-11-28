
package com.studentmanagementsystem.exception;

import org.springframework.security.access.AccessDeniedException;
import java.time.LocalDateTime; 

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
public class GlobelExceptionHandler {
	
	@ExceptionHandler(EntityNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFound(
			EntityNotFoundException exception){
		
		 return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage());
	}
	
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(
            DuplicateResourceException exception) {

    	return buildResponse(HttpStatus.CONFLICT, exception.getMessage());
    }
    
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDenied(
    		AccessDeniedException exception){
    	
    	return buildResponse(HttpStatus.FORBIDDEN, exception.getMessage());
    }
    
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(
            IllegalArgumentException exception) {

        return buildResponse(
                HttpStatus.BAD_REQUEST, exception.getMessage());
    }
    
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ErrorResponse> handleIllegalState(
            IllegalStateException exception) {

        return buildResponse(
                HttpStatus.CONFLICT, exception.getMessage());
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
    		MethodArgumentNotValidException exception ){
    	
    	String message = exception.getBindingResult()
                 .getAllErrors()
                 .stream()
                 .findFirst()
                 .map(error -> error.getDefaultMessage())
                 .orElse("Validation failed");
    	return buildResponse(HttpStatus.BAD_REQUEST, message);
    }
    
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleInvalidRequest(
            HttpMessageNotReadableException exception) {
    	
    	return buildResponse(HttpStatus.BAD_REQUEST,"Invalid request body");
    }
    
    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status,
    		String message){
    	
    	ErrorResponse response = new ErrorResponse(
                status.value(),
                message,
                LocalDateTime.now());
    	
    	return ResponseEntity.status(status).body(response);
    }
}
