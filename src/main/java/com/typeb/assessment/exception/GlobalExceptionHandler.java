package com.typeb.assessment.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
		@ExceptionHandler(InvalidInputExeption.class)
		public  ResponseEntity<Map<String, Object>> handleInvalidInputException(InvalidInputExeption ex){
			
			Map<String, Object> error = new HashMap<>();
			error.put("status", HttpStatus.BAD_REQUEST.value());
			error.put("error", ex.getMessage());
			
			return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
			
		}
		
		
		@ExceptionHandler(MissingServletRequestParameterException.class)
		public  ResponseEntity<Map<String, Object>> handleMissingParam(MissingServletRequestParameterException ex){
			
			Map<String, Object> error = new HashMap<>();
			error.put("status", HttpStatus.BAD_REQUEST.value());
			error.put("error", ex.getMessage());
			
			return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
			
		}
		
		
	
}
