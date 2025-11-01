package com.example.Student_Management_Form_SB.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<String> notfound(StudentNotFoundException sn){
		return new ResponseEntity<String>(sn.getMessage(), HttpStatus.NOT_FOUND);
	}

}
