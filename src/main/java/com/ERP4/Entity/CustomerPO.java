package com.ERP4.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class CustomerPO {
      
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 public Integer id;
	 public String customerPONumber;
	 public String poDate;
	 public String companyName;
	 public String contact;
	 public String itemCode;
	 public String description;
	 public String quantityOrdered;
	 public String unit;
	 public String unitPrice;
	 public String totalPrice;
	 public String deliveryDate;
	 public String shippingAddress;
	 public String currency;
	 public String taxes;
	 public String grandTotal;
	 
	 public Integer getId() {
		 return id;
	 }
	 public void setId(Integer id) {
		 this.id = id;
	 }
	 public String getCustomerPONumber() {
		 return customerPONumber;
	 }
	 public void setCustomerPONumber(String customerPONumber) {
		 this.customerPONumber = customerPONumber;
	 }
	 public String getPoDate() {
		 return poDate;
	 }
	 public void setPoDate(String poDate) {
		 this.poDate = poDate;
	 }
	 public String getCompanyName() {
		 return companyName;
	 }
	 public void setCompanyName(String companyName) {
		 this.companyName = companyName;
	 }
	 public String getContact() {
		 return contact;
	 }
	 public void setContact(String contact) {
		 this.contact = contact;
	 }
	 public String getItemCode() {
		 return itemCode;
	 }
	 public void setItemCode(String itemCode) {
		 this.itemCode = itemCode;
	 }
	 public String getDescription() {
		 return description;
	 }
	 public void setDescription(String description) {
		 this.description = description;
	 }
	 public String getQuantityOrdered() {
		 return quantityOrdered;
	 }
	 public void setQuantityOrdered(String quantityOrdered) {
		 this.quantityOrdered = quantityOrdered;
	 }
	 public String getUnit() {
		 return unit;
	 }
	 public void setUnit(String unit) {
		 this.unit = unit;
	 }
	 public String getUnitPrice() {
		 return unitPrice;
	 }
	 public void setUnitPrice(String unitPrice) {
		 this.unitPrice = unitPrice;
	 }
	 public String getTotalPrice() {
		 return totalPrice;
	 }
	 public void setTotalPrice(String totalPrice) {
		 this.totalPrice = totalPrice;
	 }
	 public String getDeliveryDate() {
		 return deliveryDate;
	 }
	 public void setDeliveryDate(String deliveryDate) {
		 this.deliveryDate = deliveryDate;
	 }
	 public String getShippingAddress() {
		 return shippingAddress;
	 }
	 public void setShippingAddress(String shippingAddress) {
		 this.shippingAddress = shippingAddress;
	 }
	 public String getCurrency() {
		 return currency;
	 }
	 public void setCurrency(String currency) {
		 this.currency = currency;
	 }
	 public String getTaxes() {
		 return taxes;
	 }
	 public void setTaxes(String taxes) {
		 this.taxes = taxes;
	 }
	 public String getGrandTotal() {
		 return grandTotal;
	 }
	 public void setGrandTotal(String grandTotal) {
		 this.grandTotal = grandTotal;
	 }
	 public CustomerPO(Integer id, String customerPONumber, String poDate, String companyName, String contact,
			String itemCode, String description, String quantityOrdered, String unit, String unitPrice,
			String totalPrice, String deliveryDate, String shippingAddress, String currency, String taxes,
			String grandTotal) {
		super();
		this.id = id;
		this.customerPONumber = customerPONumber;
		this.poDate = poDate;
		this.companyName = companyName;
		this.contact = contact;
		this.itemCode = itemCode;
		this.description = description;
		this.quantityOrdered = quantityOrdered;
		this.unit = unit;
		this.unitPrice = unitPrice;
		this.totalPrice = totalPrice;
		this.deliveryDate = deliveryDate;
		this.shippingAddress = shippingAddress;
		this.currency = currency;
		this.taxes = taxes;
		this.grandTotal = grandTotal;
	 }

	 
	 
	 
	 
}
