package com.example.exception;

public class DuplicateAccountNumberException extends RuntimeException{

	public DuplicateAccountNumberException(String accountNumber) {
		super("Account already exists with account number: " + accountNumber);
	}
	
}
