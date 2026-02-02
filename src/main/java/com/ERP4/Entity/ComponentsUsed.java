package com.ERP4.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ComponentsUsed {
	
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String componentId;
	    private Integer quantityUsed;

	    @ManyToOne
	    @JoinColumn(name = "assembly_id" , nullable = false)
	    private AssemblyProcess assemblyProcess;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getComponentId() {
			return componentId;
		}

		public void setComponentId(String componentId) {
			this.componentId = componentId;
		}

		public Integer getQuantityUsed() {
			return quantityUsed;
		}

		public void setQuantityUsed(Integer quantityUsed) {
			this.quantityUsed = quantityUsed;
		}

		public AssemblyProcess getAssemblyProcess() {
			return assemblyProcess;
		}

		public void setAssemblyProcess(AssemblyProcess assemblyProcess) {
			this.assemblyProcess = assemblyProcess;
		}

		public ComponentsUsed(Long id, String componentId, Integer quantityUsed, AssemblyProcess assemblyProcess) {
			super();
			this.id = id;
			this.componentId = componentId;
			this.quantityUsed = quantityUsed;
			this.assemblyProcess = assemblyProcess;
		}
	    
	    
	    

	}
	


