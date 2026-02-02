package com.ERP4.Entity;

import java.time.LocalDate;

import org.hibernate.annotations.ValueGenerationType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProductionDetails {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	public long id;
	public String ProductionOrderId;
	public String machineName;
	public LocalDate StartDate_Time;
	public LocalDate EndDate_Time;
	
	//setters and Getters
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getProductionOrderId() {
		return ProductionOrderId;
	}
	public void setProductionOrderId(String productionOrderId) {
		ProductionOrderId = productionOrderId;
	}
	public String getMachineName() {
		return machineName;
	}
	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}
	public LocalDate getStartDate_Time() {
		return StartDate_Time;
	}
	public void setStartDate_Time(LocalDate startDate_Time) {
		StartDate_Time = startDate_Time;
	}
	public LocalDate getEndDate_Time() {
		return EndDate_Time;
	}
	public void setEndDate_Time(LocalDate endDate_Time) {
		EndDate_Time = endDate_Time;
	}
	public ProductionDetails(long id, String productionOrderId, String machineName, LocalDate startDate_Time,
			LocalDate endDate_Time) {
		super();
		this.id = id;
		ProductionOrderId = productionOrderId;
		this.machineName = machineName;
		StartDate_Time = startDate_Time;
		EndDate_Time = endDate_Time;
	}
	public ProductionDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
	
}
