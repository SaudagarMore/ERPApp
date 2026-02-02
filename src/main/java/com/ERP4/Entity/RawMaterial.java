package com.ERP4.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="rawMaterial")
public class RawMaterial {
	
	public RawMaterial() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;
	
	public String materialId;
    public String materialName;
    public String materialCode;
    public String materialType;
    public String category;
    public String subcategory;
    public String unit;
    public Integer hsnCode;
    public Integer gstRate;
    public float basePrice;
    public String currency;
    public Integer minimumStockLevel;
    public String reorderLevel;
    
    
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getMaterialId() {
		return materialId;
	}
	public void setMaterialId(String materialId) {
		this.materialId = materialId;
	}
	public String getMaterialName() {
		return materialName;
	}
	public void setMaterialName(String materialName) {
		this.materialName = materialName;
	}
	public String getMaterialCode() {
		return materialCode;
	}
	public void setMaterialCode(String materialCode) {
		this.materialCode = materialCode;
	}
	public String getMaterialType() {
		return materialType;
	}
	public void setMaterialType(String materialType) {
		this.materialType = materialType;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getSubcategory() {
		return subcategory;
	}
	public void setSubcategory(String subcategory) {
		this.subcategory = subcategory;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public Integer getHsnCode() {
		return hsnCode;
	}
	public void setHsnCode(Integer hsnCode) {
		this.hsnCode = hsnCode;
	}
	public Integer getGstRate() {
		return gstRate;
	}
	public void setGstRate(Integer gstRate) {
		this.gstRate = gstRate;
	}
	public float getBasePrice() {
		return basePrice;
	}
	public void setBasePrice(float basePrice) {
		this.basePrice = basePrice;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Integer getMinimumStockLevel() {
		return minimumStockLevel;
	}
	public void setMinimumStockLevel(Integer minimumStockLevel) {
		this.minimumStockLevel = minimumStockLevel;
	}
	public String getReorderLevel() {
		return reorderLevel;
	}
	public void setReorderLevel(String reorderLevel) {
		this.reorderLevel = reorderLevel;
	}
	public RawMaterial(Integer id, String materialId, String materialName, String materialCode, String materialType,
			String category, String subcategory, String unit, Integer hsnCode, Integer gstRate, float basePrice,
			String currency, Integer minimumStockLevel, String reorderLevel) {
		super();
		this.id = id;
		this.materialId = materialId;
		this.materialName = materialName;
		this.materialCode = materialCode;
		this.materialType = materialType;
		this.category = category;
		this.subcategory = subcategory;
		this.unit = unit;
		this.hsnCode = hsnCode;
		this.gstRate = gstRate;
		this.basePrice = basePrice;
		this.currency = currency;
		this.minimumStockLevel = minimumStockLevel;
		this.reorderLevel = reorderLevel;
	}
	
    
    
    
    
//    public String storageCondition;
//    public String specifications;
//    public String batchTrackingRequired;
//    public String lotNumberSeries;
//    public String expiryApplicable;
//    public String weightPerUnit;
//    public String length;
//    public String width;
//    public String thickness;
//    public String color;
//    public String brand;
//    public String supplierId;
//    public String qcRequired;
}
