package com.ecommerce.controller;
import com.ecommerce.model.Product;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
public class ProductController {
    private List<Product> productList = new ArrayList<>();
    public void addProduct(Product product) {
        productList.add(product);
    }
    public List<Product> getAllProducts() {
        return productList;
    }
    public List<Product> searchProduct(String name) {
        return productList.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    public List<Product> sortByPrice() {
        return productList.stream()
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .collect(Collectors.toList());
    }
    public List<Product> sortByPopularity() {
        return productList.stream()
                .sorted(Comparator.comparingInt(Product::getPopularity).reversed())
                .collect(Collectors.toList());
    }
    public Product getProductById(int id) {
        return productList.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
