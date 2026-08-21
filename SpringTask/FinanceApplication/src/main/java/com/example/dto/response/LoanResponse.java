package com.example.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.enums.LoanStatus;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Data;

@Data
@JsonPropertyOrder({
	"id",
	"customerId",
	"loanType",
	"interestRate",
	"principalAmount",
	"startDate",
	"endDate",
	"status"
})
public class LoanResponse {

	private Long id;
    private Long customerId;
    private String loanType;
    private BigDecimal principalAmount;
    private BigDecimal interestRate;
    private LocalDate startDate;
    private LocalDate endDate;
    private LoanStatus status;
    
}
