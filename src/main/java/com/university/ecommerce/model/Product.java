package com.university.ecommerce.model;

/**
 * Product
 * ----------------------------------------------------------
 * A simple "data holder" class (POJO) that represents one
 * product in our shopping platform.
 *
 * Every product has:
 *   - id          : unique number used as the HASH TABLE key
 *   - name        : product name (e.g. "Laptop")
 *   - category    : which category it belongs to (e.g. "Electronics")
 *   - price       : how much it costs
 *   - salesCount  : how many times it has been ordered
 *                   (used by the MAX HEAP to find best sellers)
 *
 * There is no fancy logic here on purpose. This class only
 * stores data. The data structures do the interesting work.
 */
public class Product {

    private int id;
    private String name;
    private String category;
    private double price;
    private int salesCount;

    // Empty constructor is needed so Spring can build the object
    // automatically from incoming JSON.
    public Product() {
    }

    public Product(int id, String name, String category, double price, int salesCount) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.salesCount = salesCount;
    }

    // ----- Getters and Setters (simple read/write access) -----

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getSalesCount() {
        return salesCount;
    }

    public void setSalesCount(int salesCount) {
        this.salesCount = salesCount;
    }

    @Override
    public String toString() {
        return "Product{id=" + id + ", name=" + name + ", category=" + category
                + ", price=" + price + ", salesCount=" + salesCount + "}";
    }
}
