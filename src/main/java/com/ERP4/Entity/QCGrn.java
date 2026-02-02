package com.ERP4.Entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="qcgrn")
public class QCGrn {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="QCGRNId")
	private Integer QCGRNId;
	
	private String grnId;
	private String qcStatus;
	private String checkedBy;
	private LocalDate qcDate;
	private String remarks;
	
	@OneToMany(mappedBy="qcgrn", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<QCGRNItems> items;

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

	public QCGrn() {
		super();
		// TODO Auto-generated constructor stub
	}

	public QCGrn(String grnId, String qcStatus, String checkedBy, LocalDate qcDate, String remarks,
			List<QCGRNItems> items) {
		super();
		this.grnId = grnId;
		this.qcStatus = qcStatus;
		this.checkedBy = checkedBy;
		this.qcDate = qcDate;
		this.remarks = remarks;
		this.items = items;
	}
	
	
	
	
}
