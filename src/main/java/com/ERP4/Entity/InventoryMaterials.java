package com.ERP4.Entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="InventoryMaterials")
public class InventoryMaterials {
 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String grnId;
	private String storedBy;
	private LocalDate storageDate;
	private String remarks;
	
		

	@OneToMany(mappedBy = "saveInveMaterial", cascade = CascadeType.ALL)
	private List<InventoryItems> items;
	
	//Setters and Getters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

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

	public List<InventoryItems> getItems() {
		return items;
	}

	public void setItems(List<InventoryItems> items) {
		this.items = items;
	}

	public InventoryMaterials(Long id, String grnId, String storedBy, LocalDate storageDate, String remarks,
			List<InventoryItems> items) {
		super();
		this.id = id;
		this.grnId = grnId;
		this.storedBy = storedBy;
		this.storageDate = storageDate;
		this.remarks = remarks;
		this.items = items;
	}

	public InventoryMaterials() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
}
