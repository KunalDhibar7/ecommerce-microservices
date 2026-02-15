package com.cognizant.ecommerce.exceptions;

import java.io.Serializable;

public class InventoryNotFoundException extends RuntimeException implements Serializable {
	public InventoryNotFoundException(Long id) {
		super("Inventory item not found with id: " + id);
	}

}
