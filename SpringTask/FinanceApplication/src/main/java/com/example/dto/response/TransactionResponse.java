package com.example.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.enums.TransactionType;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Data;

@Data
@JsonPropertyOrder({
	"id",
	"accountId",
	"amount",
	"transactionType",
	"transactionDate",
	"description"
})
public class TransactionResponse {

	
	private Long id;
    private Long accountId;
    private TransactionType transactionType;
    private BigDecimal amount;
    private LocalDateTime transactionDate;
    private String description;

}
