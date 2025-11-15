package com.assignment.ordermanagementsystem.service;

import com.assignment.ordermanagementsystem.entity.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(Product product);
    Product updateProduct(Long id, Product product);
    List<Product> getAllProducts();
    Product getProductById(Long id);
}
