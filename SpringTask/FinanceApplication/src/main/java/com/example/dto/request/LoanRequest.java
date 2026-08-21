package com.example.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.enums.LoanStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class LoanRequest {

	@NotNull(message = "Customer ID is required")
	private Long customerId;
	
	@NotBlank(message = "Loan type is required")
	private String loanType;
	
	@NotNull(message = "Principal amount is required")
	@Positive(message = "Principal amount must be positive")
	private BigDecimal principalAmount;
	
	@NotNull(message = "Interest rate is required")
	@Positive(message = "Interest rate must be positive")
	private BigDecimal interestRate;
	
	@NotNull(message = "Start date is required")
	private LocalDate startDate;
	
	private LocalDate endDate;
	
	@NotNull(message = "Status is required")
	private LoanStatus status;
	
}
