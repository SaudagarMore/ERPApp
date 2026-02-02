package com.ERP4.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
public class QCDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Auto-generated primary key for QCDetails

    private Long productionOrderId; // Foreign key to ProductionOrder

    @JsonFormat(pattern = "yyyy-MM-dd") // Ensures proper JSON date parsing
    private LocalDate qcDate;

    private String qcStatus;

    private String remark;

    // --- Getters and Setters ---
    public Long getId() {
        return id;
    }

    public Long getProductionOrderId() {
        return productionOrderId;
    }

    public void setProductionOrderId(Long productionOrderId) {
        this.productionOrderId = productionOrderId;
    }

    public LocalDate getQcDate() {
        return qcDate;
    }

    public void setQcDate(LocalDate qcDate) {
        this.qcDate = qcDate;
    }

    public String getQcStatus() {
        return qcStatus;
    }

    public void setQcStatus(String qcStatus) {
        this.qcStatus = qcStatus;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    // --- Constructors ---
    public QCDetails() {}

    public QCDetails(Long productionOrderId, LocalDate qcDate, String qcStatus, String remark) {
        this.productionOrderId = productionOrderId;
        this.qcDate = qcDate;
        this.qcStatus = qcStatus;
        this.remark = remark;
    }
}
