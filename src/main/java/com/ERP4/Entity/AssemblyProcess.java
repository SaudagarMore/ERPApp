package com.ERP4.Entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class AssemblyProcess {
	
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;   // Correct primary key
	    private String productionOrderId;
	    private String assemblyTechnician;
	    private LocalDate assemblyStartDateTime;
	    private LocalDate assemblyEndDateTime;
	    private String remarks;

	    @OneToMany(mappedBy = "assemblyProcess", cascade = CascadeType.ALL, orphanRemoval = true)
	    private List<ComponentsUsed> list;

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getProductionOrderId() {
			return productionOrderId;
		}

		public void setProductionOrderId(String productionOrderId) {
			this.productionOrderId = productionOrderId;
		}

		public String getAssemblyTechnician() {
			return assemblyTechnician;
		}

		public void setAssemblyTechnician(String assemblyTechnician) {
			this.assemblyTechnician = assemblyTechnician;
		}

		public LocalDate getAssemblyStartDateTime() {
			return assemblyStartDateTime;
		}

		public void setAssemblyStartDateTime(LocalDate assemblyStartDateTime) {
			this.assemblyStartDateTime = assemblyStartDateTime;
		}

		public LocalDate getAssemblyEndDateTime() {
			return assemblyEndDateTime;
		}

		public void setAssemblyEndDateTime(LocalDate assemblyEndDateTime) {
			this.assemblyEndDateTime = assemblyEndDateTime;
		}

		public String getRemarks() {
			return remarks;
		}

		public void setRemarks(String remarks) {
			this.remarks = remarks;
		}

		public List<ComponentsUsed> getList() {
			return list;
		}

		public void setList(List<ComponentsUsed> list) {
			this.list = list;
		}

		

	    
	   
	}
