package com.product_command_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.product_command_service.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
