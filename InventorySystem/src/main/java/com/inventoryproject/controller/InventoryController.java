package com.inventoryproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventoryproject.service.Service;

@RestController
public class InventoryController {
	/*build a RESTful API for managing a basic inventory system.
	You need to implement endpoints to create, update, delete, and view inventory items. Each item has properties like name, quantity, price, etc.*/
	Service service;
	@GetMapping()
	public void fetchAllItems() {
		service.getAllItems();
	}
}
