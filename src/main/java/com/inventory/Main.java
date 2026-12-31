package com.inventory;

import com.inventory.model.Product;
import com.inventory.model.Category;
import com.inventory.service.InventoryService;
import java.math.BigDecimal;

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
    }
}