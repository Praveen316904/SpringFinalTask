package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Investment;

public interface InvestmentRepository extends JpaRepository<Investment, Long>{

	List<Investment> findByCustomerId(Long customerId);
	
	
}


