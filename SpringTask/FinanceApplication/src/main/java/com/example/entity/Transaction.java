package com.example.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.enums.TransactionType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "transactions")
@Data
public class Transaction {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;

	@ManyToOne
	@JoinColumn(name = "account_id")
	 private Account account;

	@Enumerated(EnumType.STRING)
	@Column(name = "transaction_type")
	 private TransactionType transactionType;

	 private BigDecimal amount;
	 
	 @Column(name = "transaction_date")
	 private LocalDateTime transactionDate;
	 
	 private String description;

	    @PrePersist
	    public void prePersist() {
	        if (this.transactionDate == null) {
	            this.transactionDate = LocalDateTime.now();
	        }
	    }


}
