package com.tka.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandller {

	@ExceptionHandler(ResourceNotFoundException.class)
		public String resourceNotFoundException(ResourceNotFoundException ex) {
		return ex.getMessage();
	}
	
}
