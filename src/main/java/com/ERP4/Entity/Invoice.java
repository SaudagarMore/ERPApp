package com.ERP4.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Invoice {

	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String dispatchId;
	private String invoiceType;
	private String billingAddress;
	private String shippingAddress;
	private Integer taxPercentage;
	private String additionalCharges;
	public String getDispatchId() {
		return dispatchId;
	}
	public void setDispatchId(String dispatchId) {
		this.dispatchId = dispatchId;
	}
	public String getInvoiceType() {
		return invoiceType;
	}
	public void setInvoiceType(String invoiceType) {
		this.invoiceType = invoiceType;
	}
	public String getBillingAddress() {
		return billingAddress;
	}
	public void setBillingAddress(String billingAddress) {
		this.billingAddress = billingAddress;
	}
	public String getShippingAddress() {
		return shippingAddress;
	}
	public void setShippingAddress(String shippingAddress) {
		this.shippingAddress = shippingAddress;
	}
	public Integer getTaxPercentage() {
		return taxPercentage;
	}
	public void setTaxPercentage(Integer taxPercentage) {
		this.taxPercentage = taxPercentage;
	}
	public String getAdditionalCharges() {
		return additionalCharges;
	}
	public void setAdditionalCharges(String additionalCharges) {
		this.additionalCharges = additionalCharges;
	}
	public Invoice(String dispatchId, String invoiceType, String billingAddress, String shippingAddress,
			Integer taxPercentage, String additionalCharges) {
		super();
		this.dispatchId = dispatchId;
		this.invoiceType = invoiceType;
		this.billingAddress = billingAddress;
		this.shippingAddress = shippingAddress;
		this.taxPercentage = taxPercentage;
		this.additionalCharges = additionalCharges;
	}
	
	
	
}
