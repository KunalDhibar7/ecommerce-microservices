package com.cognizant.ecommerce.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cognizant.ecommerce.dtos.InventoryRequestDTO;
import com.cognizant.ecommerce.dtos.InventoryResponseDTO;
import com.cognizant.ecommerce.services.InventoryService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {
	
	private final InventoryService inventoryService;
	
	@PostMapping("/v1.0")
	public InventoryResponseDTO createInventory(@RequestBody InventoryRequestDTO request) {
		return inventoryService.createInventory(request);
	}
	
	@GetMapping("/v1.0")
	public InventoryResponseDTO get(Long id) {
		return inventoryService.getInventoryById(id);
	}
	
	@GetMapping("/")
	public List<InventoryResponseDTO> getAll() {
		return inventoryService.getAllInventories();
	}
	
	@PutMapping("/v1.0/{id}")
	public InventoryResponseDTO update(@PathVariable Long id, @RequestBody InventoryRequestDTO request) {
		return inventoryService.updateInventory(id, request);
	}
	
	@DeleteMapping("/v1.0/{id}")
	public void delete(@PathVariable Long id) {
		inventoryService.deleteInventory(id);
	}
	
	
	

}
