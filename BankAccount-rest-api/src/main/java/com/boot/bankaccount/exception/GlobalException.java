package com.boot.bankaccount.exception;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(DuplicateAccNumberException.class)
	public ResponseEntity<ErrorResponce> handleDuplicateAccount(DuplicateAccNumberException ex, HttpServletRequest reqest){
		ErrorResponce error = new ErrorResponce(
				              LocalDate.now(),
				              HttpStatus.CONFLICT.value(),
				              HttpStatus.CONFLICT.getReasonPhrase(),
				              ex.getMessage(),
				              reqest.getRequestURI() 
				               );
		return new ResponseEntity<>(error,HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(AccountNotFoundException.class)
	public ResponseEntity<ErrorResponce> handlingAccountNotFoundException(AccountNotFoundException ex , HttpServletRequest request){
		ErrorResponce error = new ErrorResponce(
				  LocalDate.now(),
				  HttpStatus.NOT_FOUND.value(),
				  HttpStatus.NOT_FOUND.getReasonPhrase(),
				  ex.getMessage(),
				  request.getRequestURI()
				  );
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);	
	}
}
