package com.ERP4.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ProductionList {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
	public long ProductionId;
	public Integer MaterialId;
	public String MaterialName;
	public String QuantityForProduction;
	

	@ManyToOne
	@JoinColumn(name = "prod_id")
	public ProductionOrder Prod;

	//getters and Setters

	public long getProductionId() {
		return ProductionId;
	}


	public void setProductionId(long productionId) {
		ProductionId = productionId;
	}


	public Integer getMaterialId() {
		return MaterialId;
	}


	public void setMaterialId(Integer materialId) {
		MaterialId = materialId;
	}


	public String getMaterialName() {
		return MaterialName;
	}


	public void setMaterialName(String materialName) {
		MaterialName = materialName;
	}


	public String getQuantityForProduction() {
		return QuantityForProduction;
	}


	public void setQuantityForProduction(String quantityForProduction) {
		QuantityForProduction = quantityForProduction;
	}


	public ProductionOrder getProd() {
		return Prod;
	}


	public void setProd(ProductionOrder prod) {
		Prod = prod;
	}
	

	
	
	
	
	
	
	
}
