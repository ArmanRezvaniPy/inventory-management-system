package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.model.Category;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Locale;
import java.util.ArrayList;
import java.math.BigDecimal;
import java.util.Comparator;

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

    public List<Product> searchProductsByName (String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException("Search keyword cannot be null or blank.");
        }

        List <Product> matchingProducts = new ArrayList<>();

        String searchKeyword = keyword.trim().toLowerCase(Locale.ROOT);

        for (Product product : products.values()) {
            if (product.getName().toLowerCase(Locale.ROOT).contains(searchKeyword)) {
                matchingProducts.add(product);
            }
        }

        return matchingProducts;
    }

    public List<Product> filterProductsByCategory(Category category) {

    if (category == null) {
        throw new IllegalArgumentException("Category cannot be null.");
    }

    List<Product> matchingProducts = new ArrayList<>();

    for (Product product : products.values()) {

        if (product.getCategory() == category) {
            matchingProducts.add(product);
        }
    }

    return matchingProducts;
    }

    public void restockProduct(int id, int amount) {

        if (amount <= 0) {    
            throw new IllegalArgumentException("Restock amount must be positive.");
        }

        Product product = findProductById(id);

        int newQuantity = Math.addExact(product.getQuantity(), amount);

        product.setQuantity(newQuantity);
    }

    public void sellProduct(int id, int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Sell amount must be positive.");
        }

        Product product = findProductById(id);

        if (amount > product.getQuantity()) {
            throw new IllegalArgumentException("Insufficient stock.");
        }

        product.setQuantity(product.getQuantity() - amount);
    }

    public List<Product> sortProductsByName () {
        List<Product> sortedProducts = getAllProducts();   
        
        sortedProducts.sort(Comparator.comparing(Product :: getName, String.CASE_INSENSITIVE_ORDER));

        return sortedProducts;
    }

    public List<Product> sortProductsByPrice(boolean ascending) {

        List<Product> sortedProducts = getAllProducts();

        Comparator<Product> comparator =
            Comparator.comparing(Product::getPrice);

        if (!ascending) {
            comparator = comparator.reversed();
        }

        sortedProducts.sort(comparator);

        return sortedProducts;
    }   

    public List<Product> sortProductsByQuantity(boolean ascending) {

        List<Product> sortedProducts = getAllProducts();

        Comparator<Product> comparator =
            Comparator.comparingInt(Product::getQuantity);

        if (!ascending) {
            comparator = comparator.reversed();
        }

        sortedProducts.sort(comparator);

        return sortedProducts;
    }   
    

}