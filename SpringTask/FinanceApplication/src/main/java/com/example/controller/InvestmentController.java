package com.example.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.request.InvestmentRequest;
import com.example.dto.response.InvestmentResponse;
import com.example.service.InvestmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/investments")
public class InvestmentController {

	private final InvestmentService service;

    public InvestmentController(InvestmentService service) {
        this.service = service;
    }

	@PostMapping
	public ResponseEntity<InvestmentResponse> create(@Valid @RequestBody InvestmentRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
	}

	@GetMapping
	public ResponseEntity<List<InvestmentResponse>> getAll() {
		return ResponseEntity.ok(service.getAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<InvestmentResponse> getById(@PathVariable Long id) {

		return ResponseEntity.ok(service.getById(id));
	}

	@GetMapping("/customer/{customerId}")
	public ResponseEntity<List<InvestmentResponse>> getByCustomerId(@PathVariable Long customerId) {

		return ResponseEntity.ok(service.getByCustomerId(customerId));
	}

	@PutMapping("/{id}")
	public ResponseEntity<InvestmentResponse> update(@PathVariable Long id,
			@Valid @RequestBody InvestmentRequest request) {

		return ResponseEntity.ok(service.update(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {

		service.delete(id);

		return ResponseEntity.noContent().build();
	
	}


}
