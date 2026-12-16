package com.pathfinderApplication.PathFinderApplication.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex){
		
		ErrorResponse error = new ErrorResponse("Bad Request",ex.getMessage(),HttpStatus.BAD_REQUEST.value());
		
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleMethodArgument(MethodArgumentNotValidException ex){
		String message = ex.getBindingResult()
				           .getFieldErrors()
				           .stream()
				           .map(error ->error.getField() + ": " + error.getDefaultMessage())
				           .findFirst()
				           .orElse("Invalid request");
	    ErrorResponse error = new ErrorResponse("rows must be greater than or equal to 1",message,HttpStatus.BAD_REQUEST.value());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorResponse> handleInvalidJson(HttpMessageNotReadableException ex){
		ErrorResponse error = new ErrorResponse("Bad Request","Invalid or malformed JSON request",HttpStatus.BAD_REQUEST.value());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
}
