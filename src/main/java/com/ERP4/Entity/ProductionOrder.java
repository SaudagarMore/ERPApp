package com.ERP4.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class ProductionOrder {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 public Long id;
	 public String FGName;
	 public String CustomerName;
	 public String ProductionMachine;
	 public String CompletionWarehouse;
	 public Boolean AssemblyRequired;
	 public String Status;
	 
	 @OneToMany(mappedBy = "Prod", cascade = CascadeType.ALL, orphanRemoval = true)
	 public List<ProductionList> list;
	 
	//getters and Setters

	 public Long getId() {
		 return id;
	 }

	 public void setId(Long id) {
		 this.id = id;
	 }

	 public String getFGName() {
		 return FGName;
	 }

	 public void setFGName(String fGName) {
		 FGName = fGName;
	 }

	 public String getCustomerName() {
		 return CustomerName;
	 }

	 public void setCustomerName(String customerName) {
		 CustomerName = customerName;
	 }

	 public String getProductionMachine() {
		 return ProductionMachine;
	 }

	 public void setProductionMachine(String productionMachine) {
		 ProductionMachine = productionMachine;
	 }

	 public String getCompletionWarehouse() {
		 return CompletionWarehouse;
	 }

	 public void setCompletionWarehouse(String completionWarehouse) {
		 CompletionWarehouse = completionWarehouse;
	 }

	 public Boolean getAssemblyRequired() {
		 return AssemblyRequired;
	 }

	 public void setAssemblyRequired(Boolean assemblyRequired) {
		 AssemblyRequired = assemblyRequired;
	 }

	 public String getStatus() {
		 return Status;
	 }

	 public void setStatus(String status) {
		 Status = status;
	 }

	 public List<ProductionList> getList() {
		 return list;
	 }

	 public void setList(List<ProductionList> list) {
		 this.list = list;
	 }
	 
	 
		
	 

}
