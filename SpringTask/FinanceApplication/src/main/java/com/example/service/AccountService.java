package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.request.AccountRequest;
import com.example.dto.response.AccountResponse;
import com.example.entity.Account;
import com.example.entity.Customer;
import com.example.exception.AccountNotFoundException;
import com.example.exception.CustomerNotFoundException;
import com.example.exception.DuplicateAccountNumberException;
import com.example.repository.AccountRepository;
import com.example.repository.CustomerRepository;

@Service
public class AccountService {

	private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public AccountService( AccountRepository accountRepository, CustomerRepository customerRepository) {
		
    	this.accountRepository = accountRepository;
		this.customerRepository = customerRepository;
    	
    }

    public AccountResponse create(AccountRequest request) {
    	
		Customer customer = customerRepository.findById(request.getCustomerId())
				.orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));

		accountRepository.findByAccountNumber(request.getAccountNumber()).ifPresent(a -> {
			throw new DuplicateAccountNumberException(request.getAccountNumber());
		});

		 Account account = new Account();

		 account.setCustomer(customer);
	     account.setAccountNumber(request.getAccountNumber());
	     account.setAccountType(request.getAccountType());
	     account.setBalance(request.getBalance());
	     account.setStatus(request.getStatus());

	     
	        Account saved = accountRepository.save(account);

	        return convertToResponse(saved);
    }
    
    public List<AccountResponse> getAll() {

        return accountRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    public AccountResponse getById(Long id) {

		Account account = accountRepository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));

        return convertToResponse(account);
    }
    
	public AccountResponse update(Long id, AccountRequest request) {

		Account account = accountRepository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));

		Customer customer = customerRepository.findById(request.getCustomerId())
				.orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));

		accountRepository.findByAccountNumber(request.getAccountNumber())
				.filter(existing -> !existing.getId().equals(id)).ifPresent(a -> {
					throw new DuplicateAccountNumberException(request.getAccountNumber());
				});

		account.setCustomer(customer);
		account.setAccountNumber(request.getAccountNumber());
		account.setAccountType(request.getAccountType());
		account.setBalance(request.getBalance());
		account.setStatus(request.getStatus());

		return convertToResponse(accountRepository.save(account));
	}

	public void delete(Long id) {

		Account account = accountRepository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));

		accountRepository.delete(account);
	}

	public List<AccountResponse> findByCustomerName(String name) {

		return accountRepository.findAccountsByCustomerName(name).stream().map(this::convertToResponse).toList();
	}

	public List<AccountResponse> findNative(String name) {

		return accountRepository.findAccountsNative(name).stream().map(this::convertToResponse).toList();
	}

	private AccountResponse convertToResponse(Account account) {

		AccountResponse response = new AccountResponse();

		response.setId(account.getId());
		response.setCustomerId(account.getCustomer().getId());
		response.setAccountNumber(account.getAccountNumber());
		response.setAccountType(account.getAccountType());
		response.setBalance(account.getBalance());
		response.setStatus(account.getStatus());
		response.setCreatedAt(account.getCreatedAt());

		return response;
	}
}
