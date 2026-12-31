package com.inventory;

import com.inventory.model.Product;
import com.inventory.model.Category;
import com.inventory.service.InventoryService;
import java.math.BigDecimal;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        InventoryService inventory = new InventoryService();

        Product laptop = new Product(
            101, "MacBook Air", Category.ELECTRONICS,
            new BigDecimal("1200.00"), 10
        );

        Product phone = new Product(
            102, "iPhone", Category.ELECTRONICS,
            new BigDecimal("1000.00"), 3
        );

        Product chair = new Product(
            103, "Office Chair", Category.FURNITURE,
            new BigDecimal("250.00"), 5
        );

        inventory.addProduct(laptop);
        inventory.addProduct(phone);
        inventory.addProduct(chair);

        System.out.println("=== All Products ===");

        for (Product product : inventory.getAllProducts()) {
            System.out.println(product);
        }
        
        System.out.println("\n=== Find Product ===");
        System.out.println(inventory.findProductById(102));
        System.out.println("\n=== Total Inventory Value ===");
        System.out.println("$" + inventory.getTotalInventoryValue());
        System.out.println("\n=== Low Stock Products ===");

        for (Product product : inventory.getLowStockProducts(5)) {
            System.out.println(product);
        }

        System.out.println("\n=== Update Product ===");

        inventory.updateProduct(
            101,
            "MacBook Air M4",
            Category.ELECTRONICS,
            new BigDecimal("1400.00"),
            8
        );

        System.out.println(inventory.findProductById(101));

        System.out.println("\n=== Delete Product ===");

        inventory.removeProduct(103);

        for (Product product : inventory.getAllProducts()) {
            System.out.println(product);
        }

        System.out.println("\n=== Search Products ===");

        for (Product product : inventory.searchProductsByName("MAC")) {
        
            System.out.println(product);
        
        }

        System.out.println("\n=== Filter By Category ===");

        for (Product product : inventory.filterProductsByCategory(Category.ELECTRONICS)) {
        
            System.out.println(product);
        
        }

        System.out.println("\n=== Restock Product ===");

        inventory.restockProduct(101, 10);

        System.out.println(inventory.findProductById(101));

        System.out.println("\n=== Sell Product ===");

        inventory.sellProduct(101, 5);

        System.out.println(inventory.findProductById(101));


        System.out.println("\n=== Insufficient Stock Test ===");

        try {
            inventory.sellProduct(101, 100);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(inventory.findProductById(101));

        System.out.println("\n=== Sort By Name ===");

        for (Product product : inventory.sortProductsByName()) {
            System.out.println(product);
        }

        System.out.println("\n=== Sort By Price (Ascending) ===");

        for (Product product : inventory.sortProductsByPrice(true)) {
            System.out.println(product);
        }

        System.out.println("\n=== Sort By Quantity (Descending) ===");

        for (Product product : inventory.sortProductsByQuantity(false)) {
            System.out.println(product);
        }
        System.out.println("\n=== Invalid Restock Test ===");

        try {
            inventory.restockProduct(101, -5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Invalid Sell Test ===");

        try {
            inventory.sellProduct(101, 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Invalid Search Test ===");

        try {
            inventory.searchProductsByName(" ");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== No Search Results Test ===");

        System.out.println(inventory.searchProductsByName("Samsung"));

        System.out.println("\n=== Invalid Category Test ===");

        try {
            inventory.filterProductsByCategory(null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }




    }



    
    
}