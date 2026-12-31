package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.model.Category;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.math.BigDecimal;

public class InventoryService {
    private final Map<Integer, Product> products;

    public InventoryService() {
        this.products = new HashMap<>();

    }

    public void addProduct(Product product) {

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (products.containsKey(product.getId())) {
            throw new IllegalArgumentException("Product ID already exists.");
        }

        products.put(product.getId(), product);
    }

    public void removeProduct(int id) {

        if (!products.containsKey(id)) {
            throw new IllegalArgumentException("Product ID does not exist.");
        }

        products.remove(id);
    }

    public Product findProductById(int id) {

        if (!products.containsKey(id)) {
            throw new IllegalArgumentException("Product ID does not exist.");
        }

        return products.get(id);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public void updateProduct(int id, String name, Category category, BigDecimal price, int quantity) {
        Product existingProduct = findProductById(id);
        Product updatedProduct = new Product(existingProduct.getId(), name, category, price, quantity);
        products.put(id, updatedProduct);
    }

    public BigDecimal getTotalInventoryValue() {

        BigDecimal total = BigDecimal.ZERO;

        for (Product product : products.values()) {

            BigDecimal productValue = product.getPrice().multiply(BigDecimal.valueOf(product.getQuantity()));

            total = total.add(productValue);
        }

        return total;
    }

    public List<Product> getLowStockProducts(int threshold) {
        if (threshold < 0) {
            throw new IllegalArgumentException("Threshold cannot be negative.");
        }

        List<Product> lowStockProducts = new ArrayList<>();

        for (Product product : products.values()) {
            if (product.getQuantity() <= threshold) {
                lowStockProducts.add(product);
            }
        }

        return lowStockProducts;
    }

}