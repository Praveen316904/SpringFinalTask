package com.example.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;



import com.example.enums.AccountStatus;
import com.example.enums.AccountType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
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
@Table(name = "accounts")
@Data
@EntityListeners(org.springframework.data.jpa.domain.support.AuditingEntityListener.class)
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 
	@ManyToOne
	@JoinColumn(name = "customer_id")
	 private Customer customer;
	 
	@Column(name = "account_number", unique = true)
	 private String accountNumber;
	 
	@Enumerated(EnumType.STRING)
	@Column(name = "account_type")
	 private AccountType accountType;
	 
	 private BigDecimal balance;
	 
	 @Enumerated(EnumType.STRING)
	 private AccountStatus status;
	 
	 @Column(name = "created_at", updatable = false)
	 @org.springframework.data.annotation.CreatedDate
	 private LocalDateTime createdAt;
	 
	 
}
