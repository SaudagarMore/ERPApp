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
public class FinishedGoodsQC {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long productionOrderId;
	private String qcInspector;
	private String fgQcStatus;
	private Integer testedUnits;
	private Integer passedUnits;
	private Integer failedUnits;
	
	 @OneToMany(mappedBy = "fgGoodsQC", cascade = CascadeType.ALL, orphanRemoval = true)
	List<DefectTypes>type;
	
	private String remarks;
	private LocalDate qcDateTime;
	public Long getProductionOrderId() {
		return productionOrderId;
	}
	public void setProductionOrderId(Long productionOrderId) {
		this.productionOrderId = productionOrderId;
	}
	public String getQcInspector() {
		return qcInspector;
	}
	public void setQcInspector(String qcInspector) {
		this.qcInspector = qcInspector;
	}
	public String getFgQcStatus() {
		return fgQcStatus;
	}
	public void setFgQcStatus(String fgQcStatus) {
		this.fgQcStatus = fgQcStatus;
	}
	public Integer getTestedUnits() {
		return testedUnits;
	}
	public void setTestedUnits(Integer testedUnits) {
		this.testedUnits = testedUnits;
	}
	public Integer getPassedUnits() {
		return passedUnits;
	}
	public void setPassedUnits(Integer passedUnits) {
		this.passedUnits = passedUnits;
	}
	public Integer getFailedUnits() {
		return failedUnits;
	}
	public void setFailedUnits(Integer failedUnits) {
		this.failedUnits = failedUnits;
	}
	public List<DefectTypes> getType() {
		return type;
	}
	public void setType(List<DefectTypes> type) {
		this.type = type;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public LocalDate getQcDateTime() {
		return qcDateTime;
	}
	public void setQcDateTime(LocalDate qcDateTime) {
		this.qcDateTime = qcDateTime;
	}
	public FinishedGoodsQC(Long productionOrderId, String qcInspector, String fgQcStatus, Integer testedUnits,
			Integer passedUnits, Integer failedUnits, List<DefectTypes> type, String remarks, LocalDate qcDateTime) {
		super();
		this.productionOrderId = productionOrderId;
		this.qcInspector = qcInspector;
		this.fgQcStatus = fgQcStatus;
		this.testedUnits = testedUnits;
		this.passedUnits = passedUnits;
		this.failedUnits = failedUnits;
		this.type = type;
		this.remarks = remarks;
		this.qcDateTime = qcDateTime;
	}
	public FinishedGoodsQC() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
