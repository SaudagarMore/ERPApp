package com.ERP4.Entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="custpurchaseorder")
public class CustomerPurchaseOrder {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String customerId;
	private LocalDate orderDate;
	private LocalDate expectedDelivery;
	private String status;
	private Double totalAmount;
	
	
	@OneToMany(mappedBy="custPO", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<CustoPOItems> items;
	
	
	private String remarks;
	
	//Setter getter
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public List<CustoPOItems> getItems() {
		return items;
	}
	public void setItems(List<CustoPOItems> items) {
		this.items = items;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public CustomerPurchaseOrder(Long id, String customerId, LocalDate orderDate, LocalDate expectedDelivery,
			String status, Double totalAmount, List<CustoPOItems> items, String remarks) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.orderDate = orderDate;
		this.expectedDelivery = expectedDelivery;
		this.status = status;
		this.totalAmount = totalAmount;
		this.items = items;
		this.remarks = remarks;
	}
	public CustomerPurchaseOrder() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
