package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.request.InvestmentRequest;
import com.example.dto.response.InvestmentResponse;
import com.example.entity.Customer;
import com.example.entity.Investment;
import com.example.exception.CustomerNotFoundException;
import com.example.exception.InvestmentNotFoundException;
import com.example.repository.CustomerRepository;
import com.example.repository.InvestmentRepository;

@Service
public class InvestmentService {

	private final InvestmentRepository investmentRepository;
    private final CustomerRepository customerRepository;

    
    public InvestmentService(InvestmentRepository investmentRepository,CustomerRepository customerRepository) {
		
    	
		this.investmentRepository = investmentRepository;
		this.customerRepository = customerRepository;
    	
    }

	public InvestmentResponse create(InvestmentRequest request) {

		Customer customer = customerRepository.findById(request.getCustomerId())
				.orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));

		Investment investment = new Investment();
		
		investment.setCustomer(customer);
        investment.setInvestmentType(request.getInvestmentType());
        investment.setAmount(request.getAmount());
        investment.setStartDate(request.getStartDate());
        investment.setMaturityDate(request.getMaturityDate());
        investment.setStatus(request.getStatus());

        Investment saved = investmentRepository.save(investment);

        return convertToResponse(saved);
	}
    
	public List<InvestmentResponse> getAll() {

		return investmentRepository.findAll().stream().map(this::convertToResponse).toList();
	}

	public InvestmentResponse getById(Long id) {

		Investment investment = investmentRepository.findById(id)
				.orElseThrow(() -> new InvestmentNotFoundException(id));

		return convertToResponse(investment);
	}

	public List<InvestmentResponse> getByCustomerId(Long customerId) {

		return investmentRepository.findByCustomerId(customerId).stream().map(this::convertToResponse).toList();
	}

	public InvestmentResponse update(Long id, InvestmentRequest request) {

		Investment investment = investmentRepository.findById(id)
				.orElseThrow(() -> new InvestmentNotFoundException(id));

		Customer customer = customerRepository.findById(request.getCustomerId())
				.orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));

		investment.setCustomer(customer);
		investment.setInvestmentType(request.getInvestmentType());
		investment.setAmount(request.getAmount());
		investment.setStartDate(request.getStartDate());
		investment.setMaturityDate(request.getMaturityDate());
		investment.setStatus(request.getStatus());

		return convertToResponse(investmentRepository.save(investment));
	}

	public void delete(Long id) {

		Investment investment = investmentRepository.findById(id)
				.orElseThrow(() -> new InvestmentNotFoundException(id));

		investmentRepository.delete(investment);
	}

	private InvestmentResponse convertToResponse(Investment investment) {

		InvestmentResponse response = new InvestmentResponse();

		response.setId(investment.getId());
		response.setCustomerId(investment.getCustomer().getId());
		response.setInvestmentType(investment.getInvestmentType());
		response.setAmount(investment.getAmount());
		response.setStartDate(investment.getStartDate());
		response.setMaturityDate(investment.getMaturityDate());
		response.setStatus(investment.getStatus());

		return response;
		
	    }
    
}
