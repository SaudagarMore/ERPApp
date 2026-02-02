package com.ERP4.DTO;


import java.time.LocalDate;
import java.util.List;


public class GrnResponseDTO {

	private String grnId;
    private Integer vendorpoId;
    private String vendorId;
    private LocalDate receivedDate;
    private String grnStatus;
    private String receivedBy;
    private String remarks;
    private List<ItemDTO> items;
	
	public String getGrnId() {
		return grnId;
	}

	public void setGrnId(String grnId) {
		this.grnId = grnId;
	}


	public Integer getVendorpoId() {
		return vendorpoId;
	}

	public void setVendorpoId(Integer vendorpoId) {
		this.vendorpoId = vendorpoId;
	}

	public String getVendorId() {
		return vendorId;
	}

	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}

	public LocalDate getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(LocalDate receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getGrnStatus() {
		return grnStatus;
	}

	public void setGrnStatus(String grnStatus) {
		this.grnStatus = grnStatus;
	}

	public String getReceivedBy() {
		return receivedBy;
	}

	public void setReceivedBy(String receivedBy) {
		this.receivedBy = receivedBy;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public List<ItemDTO> getItems() {
		return items;
	}

	public void setItems(List<ItemDTO> items) {
		this.items = items;
	}

	public static class ItemDTO {
		private String materialId;
        private int receivedQuantity;
        private int acceptedQuantity;
        private int rejectedQuantity;
        private String batchNo;
        private LocalDate expiryDate;
        
        
		public String getMaterialId() {
			return materialId;
		}
		public void setMaterialId(String materialId) {
			this.materialId = materialId;
		}
		public int getReceivedQuantity() {
			return receivedQuantity;
		}
		public void setReceivedQuantity(int receivedQuantity) {
			this.receivedQuantity = receivedQuantity;
		}
		public int getAcceptedQuantity() {
			return acceptedQuantity;
		}
		public void setAcceptedQuantity(int acceptedQuantity) {
			this.acceptedQuantity = acceptedQuantity;
		}
		public int getRejectedQuantity() {
			return rejectedQuantity;
		}
		public void setRejectedQuantity(int rejectedQuantity) {
			this.rejectedQuantity = rejectedQuantity;
		}
		public String getBatchNo() {
			return batchNo;
		}
		public void setBatchNo(String batchNo) {
			this.batchNo = batchNo;
		}
		public LocalDate getExpiryDate() {
			return expiryDate;
		}
		public void setExpiryDate(LocalDate expiryDate) {
			this.expiryDate = expiryDate;
		}
		
}
}