package com.example.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	
	public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
		
		Map<String, String> errors = new HashMap<>();
		
		ex.getBindingResult().getFieldErrors()
				.forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

		return new ResponseEntity<>( errors, HttpStatus.BAD_REQUEST);
    }
	
	
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<Map<String, String>> customerNotFound(CustomerNotFoundException ex) {
		
		return errorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	
    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<Map<String, String>> accountNotFound(AccountNotFoundException ex) {
		
    	return errorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TransactionNotFoundException.class)
    public ResponseEntity<Map<String, String>> TransactionNotFound(TransactionNotFoundException ex){
		
    	return errorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    	
    }
    	
    @ExceptionHandler(LoanNotFoundException.class)
    public ResponseEntity<Map< String, String>> LoanNotFound(LoanNotFoundException ex){
		
    	return errorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    	
    }
	
    @ExceptionHandler(InvestmentNotFoundException.class)
    public ResponseEntity<Map<String, String>> investmentNotFound(InvestmentNotFoundException ex) {

        return errorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<Map<String, String>> duplicateEmail(DuplicateEmailException ex) {

        return errorResponse(ex.getMessage(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(DuplicateAccountNumberException.class)
    public ResponseEntity<Map<String, String>> duplicateAccountNumber(DuplicateAccountNumberException ex) {

        return errorResponse(ex.getMessage(), HttpStatus.CONFLICT);
    }
	
    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<Map<String, String>> insufficientBalance(InsufficientBalanceException ex) {

        return errorResponse(ex.getMessage(), HttpStatus.UNPROCESSABLE_CONTENT);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> dataIntegrityViolation(DataIntegrityViolationException ex) {

        return errorResponse("The request could not be completed because it violates a data constraint "
                        + "(e.g. a duplicate unique value).", HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleUnexpected(Exception ex) {

        return errorResponse("An unexpected error occurred.", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private ResponseEntity<Map<String, String>> errorResponse(String message, HttpStatus status) {
		
    	Map<String, String> error = new HashMap<>();
        error.put("error", message);
    	
    	return new ResponseEntity<>(error, status);
    	
    }    
    
	}

		
		
	

	

