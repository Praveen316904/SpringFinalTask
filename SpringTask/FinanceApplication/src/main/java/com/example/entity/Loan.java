package com.example.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.enums.LoanStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "loans")
@Data
public class Loan {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;

	@Column(name = "loan_type")
	 private String loanType;

	@Column(name = "principal_amount")
	 private BigDecimal principalAmount;
	 
	@Column(name = "interest_rate")
	 private BigDecimal interestRate;
	 
	@Column(name = "start_date")
	 private LocalDate startDate;
	 
	@Column(name = "end_date")
	 private LocalDate endDate;

	@Enumerated(EnumType.STRING)
	 private LoanStatus status;

}
