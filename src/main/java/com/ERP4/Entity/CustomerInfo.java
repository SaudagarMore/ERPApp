package com.ERP4.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="customerInfo")
public class CustomerInfo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public Integer customerId;
	public String customerName;
	public String contactPerson;
	public String email;
	public String contactNumber;
	public String billingAddress;
	public String shippingAddress;
	public String city;
	public String state;
	public String country;
	public String pincode;
	public String gstNumber;
	public String panNumber;
	public String creditLimit;
	public String paymentTerms;
	
	
	public Integer getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getContactPerson() {
		return contactPerson;
	}
	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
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
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getGstNumber() {
		return gstNumber;
	}
	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}
	public String getPanNumber() {
		return panNumber;
	}
	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}
	public String getCreditLimit() {
		return creditLimit;
	}
	public void setCreditLimit(String creditLimit) {
		this.creditLimit = creditLimit;
	}
	public String getPaymentTerms() {
		return paymentTerms;
	}
	public void setPaymentTerms(String paymentTerms) {
		this.paymentTerms = paymentTerms;
	}
	public CustomerInfo(Integer customerId, String customerName, String contactPerson, String email,
			String contactNumber, String billingAddress, String shippingAddress, String city, String state,
			String country, String pincode, String gstNumber, String panNumber, String creditLimit,
			String paymentTerms) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.contactPerson = contactPerson;
		this.email = email;
		this.contactNumber = contactNumber;
		this.billingAddress = billingAddress;
		this.shippingAddress = shippingAddress;
		this.city = city;
		this.state = state;
		this.country = country;
		this.pincode = pincode;
		this.gstNumber = gstNumber;
		this.panNumber = panNumber;
		this.creditLimit = creditLimit;
		this.paymentTerms = paymentTerms;
	}
	public CustomerInfo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
	
	
}


