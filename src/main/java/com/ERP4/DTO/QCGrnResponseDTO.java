package com.ERP4.DTO;

import java.time.LocalDate;
import java.util.List;

import com.ERP4.Entity.QCGRNItems;

public class QCGrnResponseDTO {

	private Integer QCGRNId;
	
	private String grnId;
	private String qcStatus;
	private String checkedBy;
	private LocalDate qcDate;
	private String remarks;
	private List<QCGRNItems> items;
	
	public Integer getQCGRNId() {
		return QCGRNId;
	}
	public void setQCGRNId(Integer qCGRNId) {
		QCGRNId = qCGRNId;
	}
	public String getGrnId() {
		return grnId;
	}
	public void setGrnId(String grnId) {
		this.grnId = grnId;
	}
	public String getQcStatus() {
		return qcStatus;
	}
	public void setQcStatus(String qcStatus) {
		this.qcStatus = qcStatus;
	}
	public String getCheckedBy() {
		return checkedBy;
	}
	public void setCheckedBy(String checkedBy) {
		this.checkedBy = checkedBy;
	}
	public LocalDate getQcDate() {
		return qcDate;
	}
	public void setQcDate(LocalDate qcDate) {
		this.qcDate = qcDate;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public List<QCGRNItems> getItems() {
		return items;
	}
	public void setItems(List<QCGRNItems> items) {
		this.items = items;
	}
	
	public QCGrnResponseDTO(Integer qCGRNId, String grnId, String qcStatus, String checkedBy, LocalDate qcDate,
			String remarks, List<QCGRNItems> items) {
		super();
		QCGRNId = qCGRNId;
		this.grnId = grnId;
		this.qcStatus = qcStatus;
		this.checkedBy = checkedBy;
		this.qcDate = qcDate;
		this.remarks = remarks;
		this.items = items;
	}
	
	
	
	
	
	
}
