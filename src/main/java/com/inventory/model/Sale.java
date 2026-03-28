package com.inventory.model;

import java.sql.Timestamp;

/**
 * Sale Model Class
 * Represents a sale transaction in the billing system
 */
public class Sale {
    
    private int id;
    private int productId;
    private String productName;
    private int quantity;
    private double unitPrice;
    private double totalAmount;
    private String customerName;
    private String paymentMethod;
    private Timestamp saleDate;
    
    // Constructors
    
    /**
     * Default constructor
     */
    public Sale() {
    }
    
    /**
     * Constructor without ID (for inserting new sales)
     */
    public Sale(int productId, String productName, int quantity, double unitPrice, 
                double totalAmount, String customerName, String paymentMethod) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalAmount = totalAmount;
        this.customerName = customerName;
        this.paymentMethod = paymentMethod;
    }
    
    /**
     * Full constructor with ID
     */
    public Sale(int id, int productId, String productName, int quantity, double unitPrice, 
                double totalAmount, String customerName, String paymentMethod, Timestamp saleDate) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalAmount = totalAmount;
        this.customerName = customerName;
        this.paymentMethod = paymentMethod;
        this.saleDate = saleDate;
    }
    
    // Getters and Setters
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getProductId() {
        return productId;
    }
    
    public void setProductId(int productId) {
        this.productId = productId;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public double getUnitPrice() {
        return unitPrice;
    }
    
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public Timestamp getSaleDate() {
        return saleDate;
    }
    
    public void setSaleDate(Timestamp saleDate) {
        this.saleDate = saleDate;
    }
    
    // Utility Methods
    
    @Override
    public String toString() {
        return "Sale{" +
                "id=" + id +
                ", productId=" + productId +
                ", productName='" + productName + '\'' +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", totalAmount=" + totalAmount +
                ", customerName='" + customerName + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", saleDate=" + saleDate +
                '}';
    }
    
    /**
     * Validate sale data
     * @return true if valid, false otherwise
     */
    public boolean isValid() {
        return productId > 0 &&
               productName != null && !productName.trim().isEmpty() &&
               quantity > 0 &&
               unitPrice >= 0 &&
               totalAmount >= 0 &&
               paymentMethod != null && !paymentMethod.trim().isEmpty();
    }
}
