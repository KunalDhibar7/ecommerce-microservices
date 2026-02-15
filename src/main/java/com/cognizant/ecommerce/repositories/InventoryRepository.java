package com.cognizant.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cognizant.ecommerce.entities.Inventory;


public interface InventoryRepository extends JpaRepository<Inventory, Long>{
	
	

}
