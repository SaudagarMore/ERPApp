package com.ERP4.DTO;

import java.time.LocalDate;

public class InventoryDTO {

	private String grnId;
	private String storedBy;
	private LocalDate storageDate;
	private String remarks;
	
	public String getGrnId() {
		return grnId;
	}
	public void setGrnId(String grnId) {
		this.grnId = grnId;
	}
	public String getStoredBy() {
		return storedBy;
	}
	public void setStoredBy(String storedBy) {
		this.storedBy = storedBy;
	}
	public LocalDate getStorageDate() {
		return storageDate;
	}
	public void setStorageDate(LocalDate storageDate) {
		this.storageDate = storageDate;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public InventoryDTO(String grnId, String storedBy, LocalDate storageDate, String remarks) {
		super();
		this.grnId = grnId;
		this.storedBy = storedBy;
		this.storageDate = storageDate;
		this.remarks = remarks;
	}
	public InventoryDTO() {
		super();
		
	}
	
	
	
}
