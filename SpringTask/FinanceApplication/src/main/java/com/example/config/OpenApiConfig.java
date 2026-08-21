package com.example.config;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

	
	@Bean
	public OpenAPI financeOpenAPI() {

		return new OpenAPI()
				.info(new Info().title("Finance REST API").description("Finance Management System").version("1.0"));
	}
	 
}
