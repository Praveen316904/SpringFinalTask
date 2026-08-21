package com.example.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.enums.InvestmentStatus;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Data;

@Data
@JsonPropertyOrder({
	"id",
	"customedId",
	"investmentType",
	"amount",
	"startDate",
	"maturityDate",
	"status"
})
public class InvestmentResponse {

	    private Long id;
	    private Long customerId;
	    private String investmentType;
	    private BigDecimal amount;
	    private LocalDate startDate;
	    private LocalDate maturityDate;
	    private InvestmentStatus status;
	    
}
