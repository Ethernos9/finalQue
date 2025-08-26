package com.ethernos.finalQue.Service;

import com.ethernos.finalQue.Entities.Products;
import com.ethernos.finalQue.Exceptions.ResourceNotFoundException;
import com.ethernos.finalQue.Repo.ProdutsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProdutsRepo productRepository;

    // Create product
    public Products createProduct(Products product) {
        return productRepository.save(product);
    }

    // Get all products
    public List<Products> getAllProducts() {
        return productRepository.findAll();
    }

    // Get product by ID
    public Optional<Products> getProductById(String id) {
        return productRepository.findById(id);
    }

    // Update product
//    public Products updateProduct(String id, Products updatedProduct) {
//        return productRepository.findById(id).map(product -> {
//            product.setProductName(updatedProduct.getProductName());
//            product.setQuantity(updatedProduct.getQuantity());
//            product.setPrice(updatedProduct.getPrice());
//            product.setCategory(updatedProduct.getCategory());
//            product.setUser(updatedProduct.getUser());
//            return productRepository.save(product);
//        }).orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
//    }

    // Delete product
    public void deleteProduct(String id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
           // throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }
}