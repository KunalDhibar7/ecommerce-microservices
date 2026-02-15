package com.cognizant.ecommerce.dtos;

import lombok.Data;

@Data
public class InventoryRequestDTO {
	
	private String itemId;
	private Long quantity;
	private String warehouseLocation;
	
	
	

}
