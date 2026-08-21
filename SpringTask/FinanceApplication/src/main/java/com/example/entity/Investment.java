package com.example.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.enums.InvestmentStatus;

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
@Table(name = "investments")
@Data

public class Investment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;

	@ManyToOne
	@JoinColumn(name = "customer_id")
     private Customer customer;

	@Column(name = "investment_type")
     private String investmentType;

     private BigDecimal amount;

     @Column(name = "start_date")
     private LocalDate startDate;

     @Column(name = "maturity_date")
     private LocalDate maturityDate;
     
     @Enumerated(EnumType.STRING)
     private InvestmentStatus status;
    

}
