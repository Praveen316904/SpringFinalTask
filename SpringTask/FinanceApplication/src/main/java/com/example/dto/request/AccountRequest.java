package com.example.dto.request;

import java.math.BigDecimal;

import com.example.enums.AccountStatus;
import com.example.enums.AccountType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class AccountRequest {

	@NotNull(message = "Customer ID is required")
	private Long customerId;

	@NotBlank(message = "Account number is required")
	 private String accountNumber;

	@NotNull(message = "Account type is required")
	 private AccountType accountType;

	@NotNull(message = "Balance is required")
	@PositiveOrZero(message = "Balance cannot be negative")
	 private BigDecimal balance;

	@NotNull(message = "Status is required")
	 private AccountStatus status;
	 
}
