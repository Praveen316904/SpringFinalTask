package com.example.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CustomerRequest {

	@NotBlank(message = "Name cannot be empty")
	 private String name;
	 
	@NotBlank(message = "Email cannot be empty")
	@Email(message = "Invalid email")
	 private String email;
	 
	@NotBlank(message = "Phone cannot be empty")
	@Pattern( regexp = "[0-9]{10}", message = "Phone must contain 10 digits")
	 private String phone;

	@NotBlank(message = "Address cannot be empty")
	 private String address;

}
