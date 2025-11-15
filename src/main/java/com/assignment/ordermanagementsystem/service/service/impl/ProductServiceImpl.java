package com.assignment.ordermanagementsystem.service.service.impl;

import com.assignment.ordermanagementsystem.entity.Product;
import com.assignment.ordermanagementsystem.exception.ResourceNotFoundException;
import com.assignment.ordermanagementsystem.repository.ProductRepository;
import com.assignment.ordermanagementsystem.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product addProduct(Product product) {
        try {
            return productRepository.save(product);
        } catch (Exception e) {
            throw new RuntimeException("Failed to add product", e);
        }
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        try {
            Product existing = productRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
            existing.setStock(product.getStock());
            return productRepository.save(existing);
        } catch (Exception e) {
            throw new RuntimeException("Failed to update product", e);
        }
    }

    @Override
    public List<Product> getAllProducts() {
        try {
            return productRepository.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch products", e);
        }
    }

    @Override
    public Product getProductById(Long id) {
        try {
            return productRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch product", e);
        }
    }
}