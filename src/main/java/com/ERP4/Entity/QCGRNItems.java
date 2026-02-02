package com.ERP4.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "QCGRNItems")
public class QCGRNItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "qc_item_id")
    private Long qcItemId; // ✅ Primary key + auto increment

    private String grnItemId;
    private Integer qcQuantity;
    private String qcRemarks;
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "qcgrn_id", nullable = false)
    private QCGrn qcgrn;

    // Getters & Setters
    public Long getQcItemId() {
        return qcItemId;
    }

    public void setQcItemId(Long qcItemId) {
        this.qcItemId = qcItemId;
    }

    public String getGrnItemId() {
        return grnItemId;
    }

    public void setGrnItemId(String grnItemId) {
        this.grnItemId = grnItemId;
    }

    public Integer getQcQuantity() {
        return qcQuantity;
    }

    public void setQcQuantity(Integer qcQuantity) {
        this.qcQuantity = qcQuantity;
    }

    public String getQcRemarks() {
        return qcRemarks;
    }

    public void setQcRemarks(String qcRemarks) {
        this.qcRemarks = qcRemarks;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public QCGrn getQcgrn() {
        return qcgrn;
    }

    public void setQcgrn(QCGrn qcgrn) {
        this.qcgrn = qcgrn;
    }
}
