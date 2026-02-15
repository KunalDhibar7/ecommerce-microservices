package com.cognizant.ecommerce.mappers;

import com.cognizant.ecommerce.dtos.InventoryRequestDTO;
import com.cognizant.ecommerce.dtos.InventoryResponseDTO;
import com.cognizant.ecommerce.dtos.ItemResponseDTO;
import com.cognizant.ecommerce.entities.Inventory;

public class InventoryMapper {
	public static Inventory toEntity(InventoryRequestDTO dto) {
		return Inventory.builder()
				.itemId(dto.getItemId())
				.quantity(dto.getQuantity())
				.warehouseLocation(dto.getWarehouseLocation())
				.build();
		
	}
	public static InventoryResponseDTO toDTO(Inventory inventory) {
		return InventoryResponseDTO.builder()
				.id(inventory.getId())
				.itemId(inventory.getItemId())
				.quantity(inventory.getQuantity())
				.warehouseLocation(inventory.getWarehouseLocation())
				.lastUpdated(inventory.getLastUpdated())
				.build();
	}

}
