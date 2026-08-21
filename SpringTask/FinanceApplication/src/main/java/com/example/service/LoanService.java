package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.request.LoanRequest;
import com.example.dto.response.LoanResponse;
import com.example.entity.Customer;
import com.example.entity.Loan;
import com.example.exception.CustomerNotFoundException;
import com.example.exception.LoanNotFoundException;
import com.example.repository.CustomerRepository;
import com.example.repository.LoanRepository;

@Service
public class LoanService {
	
	private final LoanRepository loanRepository;
    private final CustomerRepository customerRepository;

	public LoanService(LoanRepository loanRepository, CustomerRepository customerRepository) {
		
		this.loanRepository = loanRepository;
		this.customerRepository = customerRepository;
    }
	
	public LoanResponse create(LoanRequest request) {

		Customer customer = customerRepository.findById(request.getCustomerId())
				.orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));

		Loan loan = new Loan();
		
		loan.setCustomer(customer);
        loan.setLoanType(request.getLoanType());
        loan.setPrincipalAmount(request.getPrincipalAmount());
        loan.setInterestRate(request.getInterestRate());
        loan.setStartDate(request.getStartDate());
        loan.setEndDate(request.getEndDate());
        loan.setStatus(request.getStatus());

        Loan saved = loanRepository.save(loan);

        return convertToResponse(saved);
        
	}
	
	public List<LoanResponse> getAll() {

		return loanRepository.findAll().stream().map(this::convertToResponse).toList();
	}

	public LoanResponse getById(Long id) {

		Loan loan = loanRepository.findById(id).orElseThrow(() -> new LoanNotFoundException(id));

		return convertToResponse(loan);
	}

	public List<LoanResponse> getByCustomerId(Long customerId) {

		return loanRepository.findByCustomerId(customerId).stream().map(this::convertToResponse).toList();
	}

	public LoanResponse update(Long id, LoanRequest request) {

		Loan loan = loanRepository.findById(id).orElseThrow(() -> new LoanNotFoundException(id));

		Customer customer = customerRepository.findById(request.getCustomerId())
				.orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));

		loan.setCustomer(customer);
		loan.setLoanType(request.getLoanType());
		loan.setPrincipalAmount(request.getPrincipalAmount());
		loan.setInterestRate(request.getInterestRate());
		loan.setStartDate(request.getStartDate());
		loan.setEndDate(request.getEndDate());
		loan.setStatus(request.getStatus());

		return convertToResponse(loanRepository.save(loan));
	}

	public void delete(Long id) {

		Loan loan = loanRepository.findById(id).orElseThrow(() -> new LoanNotFoundException(id));

		loanRepository.delete(loan);
	}

	private LoanResponse convertToResponse(Loan loan) {

		LoanResponse response = new LoanResponse();

		response.setId(loan.getId());
		response.setCustomerId(loan.getCustomer().getId());
		response.setLoanType(loan.getLoanType());
		response.setPrincipalAmount(loan.getPrincipalAmount());
		response.setInterestRate(loan.getInterestRate());
		response.setStartDate(loan.getStartDate());
		response.setEndDate(loan.getEndDate());
		response.setStatus(loan.getStatus());

		return response;
	}

}
