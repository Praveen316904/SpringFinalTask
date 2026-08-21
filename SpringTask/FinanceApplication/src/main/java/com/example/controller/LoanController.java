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

import com.example.dto.request.LoanRequest;
import com.example.dto.response.LoanResponse;
import com.example.service.LoanService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

	private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @PostMapping
	public ResponseEntity<LoanResponse> create(@Valid @RequestBody LoanRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
	}

    @GetMapping
	public ResponseEntity<List<LoanResponse>> getAll() {
		return ResponseEntity.ok(service.getAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<LoanResponse> getById(@PathVariable Long id) {

		return ResponseEntity.ok(service.getById(id));
	}

	
	@GetMapping("/customer/{customerId}")
    public ResponseEntity<List<LoanResponse>> getByCustomerId(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(service.getByCustomerId(customerId));
    }

	@PutMapping("/{id}")
	public ResponseEntity<LoanResponse> update(@PathVariable Long id, @Valid @RequestBody LoanRequest request) {

		return ResponseEntity.ok(service.update(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {

		service.delete(id);

		return ResponseEntity.noContent().build();
	}

}
