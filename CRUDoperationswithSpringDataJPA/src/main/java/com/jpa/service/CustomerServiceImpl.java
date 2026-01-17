package com.jpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.jpa.domain.Customer;
import com.jpa.dto.CustomerDTO;
import com.jpa.repo.CustomerRepository;

@Service("customerService")
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepository repo;

	public CustomerServiceImpl() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public void insertCustomer(CustomerDTO customerDTO) {
		// TODO Auto-generated method stub
		repo.saveAndFlush(customerDTO.prepareCustomEntity(customerDTO));

	}

	@Override
	public void removeCustomer(Long phoneNo) {
		// TODO Auto-generated method stub
		repo.deleteById(phoneNo);
	}

	@Override
	public CustomerDTO getCustomer(Long phoneNo) {
		// TODO Auto-generated method stub
		Optional<Customer> optionalCust = repo.findById(phoneNo);
		Customer customer = optionalCust.get();
		CustomerDTO customerDTO = customer.prepareCustomerDTO(customer);
		return customerDTO;
	}

	@Override
	public String updateCustomer(Long phoneNo, Integer newPlanId) {
		// TODO Auto-generated method stub
		Optional<Customer> optional = repo.findById(phoneNo);
		Customer customer = optional.get();
		customer.setPlanId(newPlanId);
		repo.save(customer);
		return "Updated";
	}

	@Override
	public Page<Customer> findAll(Pageable page) {
		// TODO Auto-generated method stub
		return repo.findAll(page);
	}

	@Override
	public List<Customer> findAll(Sort sort) {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
