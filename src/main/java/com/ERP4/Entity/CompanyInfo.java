package com.ERP4.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="CompanyInfo")
public class CompanyInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer companyId;
	private String companyName;
	private String email;
	private String country;
	private String state;
	private String district;
	private String telephone;
	private String gstNumber;
	private String contactNumber;
	private String fax;
	private String password;
	
	
	public Integer getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Integer companyId) {
		this.companyId = companyId;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getState() {
		
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getDistrict() {
		return district;
	}
	public void setDistrict(String district) {
		this.district = district;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public String getGstNumber() {
		return gstNumber;
	}
	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public String getFax() {
		return fax;
	}
	public void setFax(String fax) {
		this.fax = fax;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public CompanyInfo(Integer companyId, String companyName, String email, String country, String state,
			String district, String telephone, String gstNumber, String contactNumber, String fax, String password) {
		super();
		this.companyId = companyId;
		this.companyName = companyName;
		this.email = email;
		this.country = country;
		this.state = state;
		this.district = district;
		this.telephone = telephone;
		this.gstNumber = gstNumber;
		this.contactNumber = contactNumber;
		this.fax = fax;
		this.password = password;
	}
	public CompanyInfo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
