package com.ERP4.DTO;

import com.ERP4.Entity.CustomerPurchaseOrder;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class CustomerPOItemsDTO {

	
	private String productId;
	private Integer quantity;
	private double unitPrice;
	
	public CustomerPOItemsDTO(String productId, Integer quantity, double unitPrice) {
		super();
		this.productId = productId;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
	}

	public CustomerPOItemsDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
