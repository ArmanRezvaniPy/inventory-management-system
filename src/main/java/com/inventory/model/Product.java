package com.inventory.model;

import java.math.BigDecimal;

public class Product {

    private final int id;
    private String name;
    private String category;
    private BigDecimal price;
    private int quantity;

    //constructor 
    public Product (int id, String name, String category, BigDecimal price, int quantity ) {

        if (id <= 0) {
            throw new IllegalArgumentException ("Product ID must be positive.");
        }

        this.id = id;
        setName(name);
        setCategory(category);
        setPrice(price);
        setQuantity(quantity);
    }

    //getters 
    public int getID () {
        return id;
    }
    
    public String getName () {
        return name;
    }

    public String getCategory () {
        return category;
    }

    public BigDecimal getPrice () {
        return price;
    }

    public int getQuantity () {
        return quantity;
    }

    //setter
    public void setName (String name){

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }

        this.name = name;
    }

    public void setCategory (String category) {

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Product category cannot be empty.");
        }

        this.category = category;
    }

    public void setPrice (BigDecimal price) {

        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be null or negative.");
        } 

        this.price = price;
    }

    public void setQuantity (int quantity){

        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }

    @Override 
    public String toString() {
        return "Product{" + 
                "id=" + id + 
                ", name="+ name + 
                ", category="+ category + 
                ", price="+price + 
                ", quantity="+ quantity+ 
                "}";
    }
}

