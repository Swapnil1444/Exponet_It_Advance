package com.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.proxy.EntityNotFoundDelegate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dto.MovieApiResponce;

import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
public class GobleExceptionHandlar {

	@ExceptionHandler(exception = MethodArgumentNotValidException.class)
	public ResponseEntity<MovieApiResponce> argumnetMissMatch(MethodArgumentNotValidException e) {

		List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
		Map<String, String> mapError = new HashMap<>();

		for (FieldError fieldError : fieldErrors) {
			String key = fieldError.getField();
			String value = fieldError.getDefaultMessage();
			mapError.put(key, value);
		}

		return new ResponseEntity<MovieApiResponce>(MovieApiResponce.builder().data(mapError).success(false)
				.timeStamp(LocalDateTime.now()).msg("Method Argumnet Error").statusCode(400).build(),
				HttpStatus.BAD_REQUEST);

	}
	
	@ExceptionHandler(exception = EntityNotFoundException.class)
	public ResponseEntity<MovieApiResponce> entityNotFoundException(EntityNotFoundException e) {
		return new ResponseEntity<MovieApiResponce>(MovieApiResponce.builder().data(null).success(false)
				.timeStamp(LocalDateTime.now()).msg(e.getMessage()).statusCode(400).build(),
				HttpStatus.BAD_REQUEST);
	}
	
	
	
	
	

}
