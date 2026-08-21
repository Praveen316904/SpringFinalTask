package com.example.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.enums.AccountStatus;
import com.example.enums.AccountType;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Data;

@Data
@JsonPropertyOrder({
    "id",
    "customerId",
    "accountNumber",
    "accountType",
    "balance",
    "status",
    "createdAt"
})
public class AccountResponse {

	private Long id;
    private Long customerId;
    private String accountNumber;
    private AccountType accountType;
    private BigDecimal balance;
    private AccountStatus status;
    private LocalDateTime createdAt;
}
