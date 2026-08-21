package com.example.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.request.TransactionRequest;
import com.example.dto.response.TransactionResponse;
import com.example.entity.Account;
import com.example.entity.Transaction;
import com.example.enums.TransactionType;
import com.example.exception.AccountNotFoundException;
import com.example.exception.InsufficientBalanceException;
import com.example.exception.TransactionNotFoundException;
import com.example.repository.AccountRepository;
import com.example.repository.TransactionRepository;

import jakarta.transaction.Transactional;

@Service
public class TransactionService {

	 private final TransactionRepository transactionRepository;
	    private final AccountRepository accountRepository;
	    
		public TransactionService(TransactionRepository transactionRepository, AccountRepository accountRepository) {

			this.transactionRepository = transactionRepository;
			this.accountRepository = accountRepository;
	    }
		
		@Transactional
		public TransactionResponse create(TransactionRequest request) {
			
			Account account = accountRepository.findById(request.getAccountId())
					.orElseThrow(() -> new AccountNotFoundException(request.getAccountId()));

			applyBalanceChange(account, request.getTransactionType(), request.getAmount());
			accountRepository.save(account);

			Transaction transaction = new Transaction();

			transaction.setAccount(account);
			transaction.setTransactionType(request.getTransactionType());
			transaction.setAmount(request.getAmount());
			transaction.setDescription(request.getDescription());

			Transaction saved = transactionRepository.save(transaction);

			return convertToResponse(saved);

		}
		
		public List<TransactionResponse> getAll() {

			return transactionRepository.findAll().stream().map(this::convertToResponse).toList();
		}

		public TransactionResponse getById(Long id) {

			Transaction transaction = transactionRepository.findById(id)
					.orElseThrow(() -> new TransactionNotFoundException(id));

			return convertToResponse(transaction);
		}

		public TransactionResponse update(Long id, TransactionRequest request) {

			Transaction transaction = transactionRepository.findById(id)
					.orElseThrow(() -> new TransactionNotFoundException(id));

			Account newAccount = accountRepository.findById(request.getAccountId())
					.orElseThrow(() -> new AccountNotFoundException(request.getAccountId()));

			// Reverse the old transaction's effect on its original account.
			Account oldAccount = transaction.getAccount();
			reverseBalanceChange(oldAccount, transaction.getTransactionType(), transaction.getAmount());
			accountRepository.save(oldAccount);

			// Apply the new transaction details to the (possibly different) account.
			applyBalanceChange(newAccount, request.getTransactionType(), request.getAmount());
			accountRepository.save(newAccount);

			transaction.setAccount(newAccount);
			transaction.setTransactionType(request.getTransactionType());
			transaction.setAmount(request.getAmount());
			transaction.setDescription(request.getDescription());

			return convertToResponse(transactionRepository.save(transaction));
		}

		@Transactional
		public void delete(Long id) {

			Transaction transaction = transactionRepository.findById(id)
					.orElseThrow(() -> new TransactionNotFoundException(id));

			Account account = transaction.getAccount();
			reverseBalanceChange(account, transaction.getTransactionType(), transaction.getAmount());
			accountRepository.save(account);

			transactionRepository.delete(transaction);
		}

		private void applyBalanceChange(Account account, TransactionType type, BigDecimal amount) {

			switch (type) {
			case DEPOSIT -> account.setBalance(account.getBalance().add(amount));
			case WITHDRAWAL, TRANSFER -> {
				if (account.getBalance().compareTo(amount) < 0) {
					throw new InsufficientBalanceException(account.getId());
				}
				account.setBalance(account.getBalance().subtract(amount));
			}
			}
		}

		private void reverseBalanceChange(Account account, TransactionType type, BigDecimal amount) {

			switch (type) {
			case DEPOSIT -> account.setBalance(account.getBalance().subtract(amount));
			case WITHDRAWAL, TRANSFER -> account.setBalance(account.getBalance().add(amount));
			}
		}

		private TransactionResponse convertToResponse(Transaction transaction) {

			TransactionResponse response = new TransactionResponse();

			response.setId(transaction.getId());
			response.setAccountId(transaction.getAccount().getId());
			response.setTransactionType(transaction.getTransactionType());
			response.setAmount(transaction.getAmount());
			response.setTransactionDate(transaction.getTransactionDate());
			response.setDescription(transaction.getDescription());

			return response;
		}

	}
