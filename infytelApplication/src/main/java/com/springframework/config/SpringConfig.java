package com.springframework.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.springframework.demo.Customer;

@Configuration
public class SpringConfig {
	@Bean
	public Customer customer() {
		return new Customer();
	}
}
