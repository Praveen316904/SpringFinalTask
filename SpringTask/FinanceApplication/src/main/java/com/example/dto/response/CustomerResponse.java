package com.example.dto.response;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Data;

@Data
@JsonPropertyOrder({
    "id",
    "name",
    "email",
    "phone",
    "address",
    "createdAt"
})
public class CustomerResponse {

	private Long id;
	
    private String name;
    
    private String email;
    
    private String phone;
    
    private String address;
    
    private LocalDateTime createdAt;

}
