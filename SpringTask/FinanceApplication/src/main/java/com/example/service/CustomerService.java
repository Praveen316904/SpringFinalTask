package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.request.CustomerRequest;
import com.example.dto.response.CustomerResponse;
import com.example.entity.Customer;
import com.example.exception.CustomerNotFoundException;
import com.example.exception.DuplicateEmailException;
import com.example.repository.CustomerRepository;

@Service
public class CustomerService {

	private final CustomerRepository repository;

	public CustomerService(CustomerRepository repository) {
		
		this.repository = repository;
	}

	public CustomerResponse create(CustomerRequest request) {
		
		repository.findByEmail(request.getEmail()).ifPresent(c -> {
			throw new DuplicateEmailException(request.getEmail());
		});

		Customer customer = new Customer();

		customer.setName(request.getName());
		customer.setEmail(request.getEmail());
		customer.setPhone(request.getPhone());
		customer.setAddress(request.getAddress());

		Customer saved = repository.save(customer);

		return convertToResponse(saved);

	}

	public List<CustomerResponse> getAll() {

		return repository.findAll().stream().map(this::convertToResponse).toList();
	}

	public CustomerResponse getById(Long id) {

		Customer customer = repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));

		return convertToResponse(customer);
	}
		
	public CustomerResponse update(Long id, CustomerRequest request) {

		Customer customer = repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));

		repository.findByEmail(request.getEmail()).filter(existing -> !existing.getId().equals(id)).ifPresent(c -> {
			throw new DuplicateEmailException(request.getEmail());
		});

		customer.setName(request.getName());
		customer.setEmail(request.getEmail());
		customer.setPhone(request.getPhone());
		customer.setAddress(request.getAddress());

		return convertToResponse(repository.save(customer));
	}

	public void delete(Long id) {

		Customer customer = repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));

		repository.delete(customer);
	}

	private CustomerResponse convertToResponse(Customer customer) {

		CustomerResponse response = new CustomerResponse();

		response.setId(customer.getId());
		response.setName(customer.getName());
		response.setEmail(customer.getEmail());
		response.setPhone(customer.getPhone());
		response.setAddress(customer.getAddress());
		response.setCreatedAt(customer.getCreatedAt());

		return response;
	}

}
