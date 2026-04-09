package com.app.model;

public class Cart {

    private int medId;
    private String medName;
    private double price;
    private int quantity;

    public Cart() {}

    public Cart(int medId, String medName, double price, int quantity) {
        this.medId = medId;
        this.medName = medName;
        this.price = price;
        this.quantity = quantity;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}