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

import com.example.dto.request.AccountRequest;
import com.example.dto.response.AccountResponse;
import com.example.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

	private final AccountService service;

	public AccountController(AccountService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<AccountResponse> create(@Valid @RequestBody AccountRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
	}
	
	@GetMapping
	public ResponseEntity<List<AccountResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

	@GetMapping("/{id}")
	public ResponseEntity<AccountResponse> getById(@PathVariable Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

	@PutMapping("/{id}")
	public ResponseEntity<AccountResponse> update(@PathVariable Long id, @Valid @RequestBody AccountRequest request) {

		return ResponseEntity.ok(service.update(id, request));
    }
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {

		service.delete(id);

		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/customer/{name}")
	public ResponseEntity<List<AccountResponse>> findByCustomerName(@PathVariable String name) {

		return ResponseEntity.ok(service.findByCustomerName(name));
	}

	@GetMapping("/native/{name}")
	public ResponseEntity<List<AccountResponse>> findNative(@PathVariable String name) {

		return ResponseEntity.ok(service.findNative(name));
	}
}
