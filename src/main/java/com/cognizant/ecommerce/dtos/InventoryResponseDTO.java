package com.cognizant.ecommerce.dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryResponseDTO {
	private Long id;
	private String itemId;
	private Long quantity;
	private String warehouseLocation;
	private LocalDateTime lastUpdated;
}
