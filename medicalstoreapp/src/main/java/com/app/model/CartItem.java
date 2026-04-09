package com.app.model;

public class CartItem {
    private int cartId;
    private int customerId;
    private int medId;
    private String medName;
    private int quantity;
    private double price;
	public int getCartId() {
		return cartId;
	}
	public void setCartId(int cartId) {
		this.cartId = cartId;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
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
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	public CartItem() {}
	
	public CartItem(int cartId, int customerId, int medId, String medName, int quantity, double price) {
		super();
		this.cartId = cartId;
		this.customerId = customerId;
		this.medId = medId;
		this.medName = medName;
		this.quantity = quantity;
		this.price = price;
	}
    
    // constructors, getters, setters
    
    
}