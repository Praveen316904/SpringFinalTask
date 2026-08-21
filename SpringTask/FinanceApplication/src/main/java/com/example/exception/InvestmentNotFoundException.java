package com.example.exception;

public class InvestmentNotFoundException extends RuntimeException{

	public InvestmentNotFoundException(Long id) {
		
		super("Investment not found: " + id);
	}

}
