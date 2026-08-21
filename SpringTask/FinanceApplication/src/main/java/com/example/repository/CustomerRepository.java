package com.example.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

	// Resolved via the @NamedQuery "Customer.findByEmail" declared on the Customer entity
	
	 Optional<Customer> findByEmail(String email);

}
