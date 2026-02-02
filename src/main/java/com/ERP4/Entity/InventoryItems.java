package com.ERP4.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Inventoryitems")
public class InventoryItems {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String grnItemId;
	private String materialCode;
	private String rackId;
	private String storageArea;
	private String storedQuantity;
	private String uom;
	private String remarks;
	
	
	@ManyToOne
	@JoinColumn(name = "saveInventoryMaterialID", nullable = false)
	private InventoryMaterials saveInveMaterial;
	
	//Setters and Getters
	
	public String getGrnItemId() {
		return grnItemId;
	}
	public void setGrnItemId(String grnItemId) {
		this.grnItemId = grnItemId;
	}
	public String getMaterialCode() {
		return materialCode;
	}
	public void setMaterialCode(String materialCode) {
		this.materialCode = materialCode;
	}
	public String getRackId() {
		return rackId;
	}
	public void setRackId(String rackId) {
		this.rackId = rackId;
	}
	public String getStorageArea() {
		return storageArea;
	}
	public void setStorageArea(String storageArea) {
		this.storageArea = storageArea;
	}
	public String getStoredQuantity() {
		return storedQuantity;
	}
	public void setStoredQuantity(String storedQuantity) {
		this.storedQuantity = storedQuantity;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public InventoryItems(String grnItemId, String materialCode, String rackId, String storageArea,
			String storedQuantity, String uom, String remarks) {
		super();
		this.grnItemId = grnItemId;
		this.materialCode = materialCode;
		this.rackId = rackId;
		this.storageArea = storageArea;
		this.storedQuantity = storedQuantity;
		this.uom = uom;
		this.remarks = remarks;
	}
	public InventoryItems() {
		super();
		// TODO Auto-generated constructor stub
	}
	public void setSaveInveMaterial(InventoryMaterials materials) {
		// TODO Auto-generated method stub
		
	}
	
	
	 
}
