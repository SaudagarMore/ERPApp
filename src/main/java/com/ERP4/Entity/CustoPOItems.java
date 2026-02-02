package com.ERP4.Entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CustoPOItems {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Cust_PO_itemID")
	private long id;
	private String productId;
	private Integer quantity;
	private double unitPrice;
	
	@ManyToOne
    @JoinColumn(name = "CustPOId", nullable = false)
	private CustomerPurchaseOrder custPO;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public CustomerPurchaseOrder getCustPO() {
		return custPO;
	}

	public void setCustPO(CustomerPurchaseOrder custPO) {
		this.custPO = custPO;
	}

	public CustoPOItems(long id, String productId, Integer quantity, double unitPrice, CustomerPurchaseOrder custPO) {
		super();
		this.id = id;
		this.productId = productId;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
		this.custPO = custPO;
	}

	public CustoPOItems() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
