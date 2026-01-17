package com.product_command_service.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="PRODUCT-COMMAND")
public class Product {
	@Id
	@GeneratedValue
	private Long id;
	private String name;
	private String description;
	private Double price;

}
