package com.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ExceptionHandlerExceptionResolver;

import com.dto.EmployeeApiRespose;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(exception = NullPointerException.class)
	public String handleNullPointerException() {
		return "Null Value Found";
	}

	@ExceptionHandler(exception = ResoursNotFoundException.class)
	public ResponseEntity<EmployeeApiRespose> ResourseNotFoundException(ResoursNotFoundException ex,
			HttpServletRequest request) {
		return new ResponseEntity<EmployeeApiRespose>(
				EmployeeApiRespose.builder().data(null).msg(ex.getMessage()).success(false)
						.timeStamp(LocalDateTime.now()).url(request.getRequestURI()).statusCode(404).build(),
				HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(exception = DublicateteRecordException.class)
	public ResponseEntity<EmployeeApiRespose> dublicateRecordException(DublicateteRecordException ex) {
		return new ResponseEntity<EmployeeApiRespose>(EmployeeApiRespose.builder().data(null).msg(ex.getMessage())
				.timeStamp(LocalDateTime.now()).success(false).statusCode(400).build(), HttpStatus.BAD_REQUEST);

	}

	@ExceptionHandler(exception = MethodArgumentNotValidException.class)
	public ResponseEntity<EmployeeApiRespose> methodArgumentNotValidException(MethodArgumentNotValidException ex,
			HttpServletRequest request) {
		List<FieldError> listError = ex.getBindingResult().getFieldErrors();
		Map<String, String> errMap = new HashMap<>();

		for (FieldError fieldError : listError) {
			String kay = fieldError.getField();
			String value = fieldError.getDefaultMessage();
			errMap.put(kay, value);
		}

		return new ResponseEntity<EmployeeApiRespose>(EmployeeApiRespose.builder().msg("Argument Error").data(errMap)
				.url(request.getRequestURI()).success(false).timeStamp(LocalDateTime.now()).statusCode(400).build(),
				HttpStatus.BAD_REQUEST);

	}
	
	
	@ExceptionHandler(exception = InvalidInputException.class)
	public ResponseEntity<EmployeeApiRespose> invalidInputException(InvalidInputException ex) {
		return new ResponseEntity<EmployeeApiRespose>(EmployeeApiRespose.builder().data(null).msg(ex.getMessage())
				.timeStamp(LocalDateTime.now()).success(false).statusCode(400).build(), HttpStatus.BAD_REQUEST);

	}

	
	
//	@ExceptionHandler(exception = Exception.class)
//	public String GlobalException(Exception e) {
//		return e.getMessage();
//	}
	
	
	

	
	
	
}
