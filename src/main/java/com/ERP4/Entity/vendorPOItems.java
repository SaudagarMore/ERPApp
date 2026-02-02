package com.ERP4.Entity;

import jakarta.persistence.*;

@Entity
public class vendorPOItems {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "vPOId")
	private Long vPOId;
	
	private String materialId;
	private int quantity;
	private double unitPrice;

	@ManyToOne
	@JoinColumn(name = "vendor_po_id", nullable = false)
	private VendorPO vendorPO;

	public String getMaterialId() {
		return materialId;
	}

	public void setMaterialId(String materialId) {
		this.materialId = materialId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public VendorPO getVendorPO() {
		return vendorPO;
	}

	public void setVendorPO(VendorPO vendorPO) {
		this.vendorPO = vendorPO;
	}
}