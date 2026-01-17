package com.inventoryproject.service;
import com.inventoryproject.repository.Repository;
@Service
public class Service {
	Repository repository;
	public void getAllItems() {
		// TODO Auto-generated method stub
		repository.findAll();

	}

}
