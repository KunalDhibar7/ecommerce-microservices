package com.cognizant.ecommerce.services;

import java.util.List;

import com.cognizant.ecommerce.dtos.InventoryRequestDTO;
import com.cognizant.ecommerce.dtos.InventoryResponseDTO;

public interface InventoryService {
	
	InventoryResponseDTO createInventory(InventoryRequestDTO request);
	InventoryResponseDTO getInventoryById(Long id);
	List<InventoryResponseDTO> getAllInventories();
	InventoryResponseDTO updateInventory(Long id, InventoryRequestDTO request);
	void deleteInventory(Long id);
	

}
