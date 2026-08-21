package com.example.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.enums.InvestmentStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class InvestmentRequest {

	   @NotNull(message = "Customer ID is required")
	   private Long customerId;
	   
	   @NotBlank(message = "Investment type is required")
	   private String investmentType;
	   
	   @NotNull(message = "Amount is required")
	   @Positive(message = "Amount must be positive")
	   private BigDecimal amount;
	   
	   @NotNull(message = "Start date is required")
	   private LocalDate startDate;
	   
	   private LocalDate maturityDate;
	   
	   @NotNull(message = "Status is required")
	   private InvestmentStatus status;
}
