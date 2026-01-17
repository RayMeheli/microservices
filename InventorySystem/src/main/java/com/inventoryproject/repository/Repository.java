package com.inventoryproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventoryproject.model.InventoryItems;

public interface Repository extends JpaRepository<InventoryItems,Long>{

}
