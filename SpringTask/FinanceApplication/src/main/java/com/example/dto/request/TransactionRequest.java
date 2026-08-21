package com.example.dto.request;

import java.math.BigDecimal;

import com.example.enums.TransactionType;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransactionRequest {

	@NotNull (message = "Account ID is required")
	private Long accountId;
	 
	@NotNull(message = "Transaction type is required")
	private TransactionType transactionType;
	 
	@NotNull(message = "Amount is required")
	@Positive(message = "Amount must be positive")
	private BigDecimal amount;

	private String description;

}
