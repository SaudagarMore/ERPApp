package com.ERP4.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name="vendorinfo")
public class VendorInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer vendorId;
	public String vendorName;
	public String contactPerson;
	private String email;
	public String contactNumber;
	public String address;
	public String city;
	public String state;
	public String country;
	public String pincode;
	public String gstNumber;
	public String panNumber;
	public String bankName;
	public String accountNumber;
	public String ifscCode;
	public String paymentTerms;
	
//	@OneToMany(mappedBy = "VendorInfo" )
//	private VendorPO vpo;
	
	
//	public VendorPO getVpo() {
//		return vpo;
//	}
//	public void setVpo(VendorPO vpo) {
//		this.vpo = vpo;
//	}
	public Integer getVendorId() {
		return vendorId;
	}
	public void setVendorId(Integer vendorId) {
		this.vendorId = vendorId;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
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
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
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
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getIfscCode() {
		return ifscCode;
	}
	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	public String getPaymentTerms() {
		return paymentTerms;
	}
	public void setPaymentTerms(String paymentTerms) {
		this.paymentTerms = paymentTerms;
	}
	public VendorInfo(Integer vendorId, String vendorName, String contactPerson, String email, String contactNumber,
			String address, String city, String state, String country, String pincode, String gstNumber,
			String panNumber, String bankName, String accountNumber, String ifscCode, String paymentTerms) {
		super();
		this.vendorId = vendorId;
		this.vendorName = vendorName;
		this.contactPerson = contactPerson;
		this.email = email;
		this.contactNumber = contactNumber;
		this.address = address;
		this.city = city;
		this.state = state;
		this.country = country;
		this.pincode = pincode;
		this.gstNumber = gstNumber;
		this.panNumber = panNumber;
		this.bankName = bankName;
		this.accountNumber = accountNumber;
		this.ifscCode = ifscCode;
		this.paymentTerms = paymentTerms;
	}
	public VendorInfo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
	
	
}
