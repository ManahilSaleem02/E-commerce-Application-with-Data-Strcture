package com.university.ecommerce.model;

/**
 * Order
 * ----------------------------------------------------------
 * Represents a single customer order.
 *
 * Orders are stored in a QUEUE because orders should be
 * processed in the same order they arrive — First In,
 * First Out (FIFO). The first customer to place an order
 * should be served first.
 *
 * Fields:
 *   - orderId     : a unique number for the order
 *   - productName : which product was ordered
 *   - quantity    : how many units
 *   - status      : "Pending" or "Processed"
 */
public class Order {

    private int orderId;
    private String productName;
    private int quantity;
    private String status;

    public Order() {
    }

    public Order(int orderId, String productName, int quantity) {
        this.orderId = orderId;
        this.productName = productName;
        this.quantity = quantity;
        this.status = "Pending"; // every new order starts as pending
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order{orderId=" + orderId + ", productName=" + productName
                + ", quantity=" + quantity + ", status=" + status + "}";
    }
}
