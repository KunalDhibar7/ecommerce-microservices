package com.cognizant.ecommerce.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cognizant.ecommerce.dtos.InventoryRequestDTO;
import com.cognizant.ecommerce.dtos.InventoryResponseDTO;
import com.cognizant.ecommerce.entities.Inventory;
import com.cognizant.ecommerce.exceptions.InventoryNotFoundException;
import com.cognizant.ecommerce.mappers.InventoryMapper;
import com.cognizant.ecommerce.repositories.InventoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService{
	
	private final InventoryRepository inventoryRepository;

	@Override
	public InventoryResponseDTO createInventory(InventoryRequestDTO request) {
		// TODO Auto-generated method stub
		Inventory inventory = InventoryMapper.toEntity(request);
		return InventoryMapper.toDTO(inventoryRepository.save(inventory));
	}

	@Override
	public InventoryResponseDTO getInventoryById(Long id) {
		// TODO Auto-generated method stub
		Inventory inventory = inventoryRepository.findById(id).orElseThrow(() -> new InventoryNotFoundException(id));
		return InventoryMapper.toDTO(inventory);
	}

	@Override
	public List<InventoryResponseDTO> getAllInventories() {
		return inventoryRepository.findAll().stream()
				.map(InventoryMapper::toDTO)
				.collect(Collectors.toList());
		
	}

	@Override
	public InventoryResponseDTO updateInventory(Long id, InventoryRequestDTO request) {
		// TODO Auto-generated method stub
		Inventory inventory = inventoryRepository.findById(id).orElseThrow(() -> new InventoryNotFoundException(id));
		inventory.setItemId(request.getItemId());
		inventory.setQuantity(request.getQuantity());
		inventory.setWarehouseLocation(request.getWarehouseLocation());
		return InventoryMapper.toDTO(inventoryRepository.save(inventory));
		
		
	}

	@Override
	public void deleteInventory(Long id) {
		// TODO Auto-generated method stub
		if(!inventoryRepository.existsById(id)) {
			throw new InventoryNotFoundException(id);
		}
		inventoryRepository.deleteById(id);
		
	}

}
