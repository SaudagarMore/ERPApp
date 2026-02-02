package com.ERP4.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class DefectTypes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 

    private String defectCode;  // Your custom code (NOT auto-increment)

    private String description;
    private Integer count;

    @ManyToOne
    @JoinColumn(name = "FG_Good_QC", nullable = false)
    private FinishedGoodsQC fgGoodsQC;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDefectCode() {
		return defectCode;
	}

	public void setDefectCode(String defectCode) {
		this.defectCode = defectCode;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}

	public FinishedGoodsQC getFgGoodsQC() {
		return fgGoodsQC;
	}

	public void setFgGoodsQC(FinishedGoodsQC fgGoodsQC) {
		this.fgGoodsQC = fgGoodsQC;
	}

	public DefectTypes() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DefectTypes(Long id, String defectCode, String description, Integer count, FinishedGoodsQC fgGoodsQC) {
		super();
		this.id = id;
		this.defectCode = defectCode;
		this.description = description;
		this.count = count;
		this.fgGoodsQC = fgGoodsQC;
	}
    
    
    
}