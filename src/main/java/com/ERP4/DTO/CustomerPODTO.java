package com.ERP4.DTO;

import java.time.LocalDate;
import java.util.List;

import com.ERP4.Entity.CustoPOItems;

public class CustomerPODTO {

	private String customerId;
	private LocalDate orderDate;
	private LocalDate expectedDelivery;
	private String status;
	private Double totalAmount;
	private String remarks;
	private List<CustoPOItems> items;
	
	
	
	public CustomerPODTO(String customerId, LocalDate orderDate, LocalDate expectedDelivery, String status,
			Double totalAmount, String remarks, List<CustoPOItems> items) {
		super();
		this.customerId = customerId;
		this.orderDate = orderDate;
		this.expectedDelivery = expectedDelivery;
		this.status = status;
		this.totalAmount = totalAmount;
		this.remarks = remarks;
		this.items = items;
	}



	public String getCustomerId() {
		return customerId;
	}



	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}



	public LocalDate getOrderDate() {
		return orderDate;
	}



	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}



	public LocalDate getExpectedDelivery() {
		return expectedDelivery;
	}



	public void setExpectedDelivery(LocalDate expectedDelivery) {
		this.expectedDelivery = expectedDelivery;
	}



	public String getStatus() {
		return status;
	}



	public void setStatus(String status) {
		this.status = status;
	}



	public Double getTotalAmount() {
		return totalAmount;
	}



	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}



	public String getRemarks() {
		return remarks;
	}



	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}



	public List<CustoPOItems> getItems() {
		return items;
	}



	public void setItems(List<CustoPOItems> items) {
		this.items = items;
	}
	
	
	
	
	
	
}
