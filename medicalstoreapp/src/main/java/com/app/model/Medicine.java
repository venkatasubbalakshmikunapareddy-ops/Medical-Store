package com.app.model;

import java.util.Date;

public class Medicine {
    private int medId;
    private String medName;
    private int categoryId;
    private int supplierId;
    private String batchNo;
    private Date manufactureDate;
    private Date expiryDate;
    private double price;
    private int stockQuantity;
    private String description;
    
    // constructors, getters, setters
	
    public Medicine() {}
    
	public Medicine(int medId, String medName, int categoryId, int supplierId, String batchNo, Date manufactureDate,
			Date expiryDate, double price, int stockQuantity, String description) {
		super();
		this.medId = medId;
		this.medName = medName;
		this.categoryId = categoryId;
		this.supplierId = supplierId;
		this.batchNo = batchNo;
		this.manufactureDate = manufactureDate;
		this.expiryDate = expiryDate;
		this.price = price;
		this.stockQuantity = stockQuantity;
		this.description = description;
	}
	
	public int getMedId() {
		return medId;
	}
	public void setMedId(int medId) {
		this.medId = medId;
	}
	public String getMedName() {
		return medName;
	}
	public void setMedName(String medName) {
		this.medName = medName;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public int getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(int supplierId) {
		this.supplierId = supplierId;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public Date getManufactureDate() {
		return manufactureDate;
	}
	public void setManufactureDate(Date manufactureDate) {
		this.manufactureDate = manufactureDate;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getStockQuantity() {
		return stockQuantity;
	}
	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
    
   
}