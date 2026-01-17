package com.jpa.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.jpa.domain.Customer;
import com.jpa.dto.CustomerDTO;

public interface CustomerService {
	public void insertCustomer(CustomerDTO customerDTO);

	public void removeCustomer(Long phoneNo);

	public String updateCustomer(Long phoneNo, Integer newPlanId);
	public CustomerDTO getCustomer(Long phoneNo);

	Page<Customer> findAll(Pageable page);
	List<Customer> findAll(Sort sort);
}
