package com.example.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{
	
	 Optional<Account> findByAccountNumber(String accountNumber);
	 
	// JPQL + 2 table query
     
	 @Query(""" 
             Select a From Account a Join a.customer c Where c.name = :name """)
     List<Account> findAccountsByCustomerName( @Param("name") String name);
     
	// Native query

	 @Query (value = """
	           Select a.* From accounts a Join customers c on a.customer_id = c.id Where c.name = :name
	           """, nativeQuery = true)
	    List<Account> findAccountsNative( @Param("name") String name);
	}


