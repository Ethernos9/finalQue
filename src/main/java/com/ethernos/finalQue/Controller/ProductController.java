package com.ethernos.finalQue.Controller;

import com.ethernos.finalQue.Entities.Products;
import com.ethernos.finalQue.Exceptions.ResourceNotFoundException;
import com.ethernos.finalQue.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // Create product
    @PostMapping
    public ResponseEntity<Products> createProduct(@RequestBody Products product) {
        Products createdProduct = productService.createProduct(product);
        return ResponseEntity.ok(createdProduct);
    }

    // Get all products
    @GetMapping
    public ResponseEntity<List<Products>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Products> getProductById(@PathVariable String id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

//    // Update product
//    @PutMapping("/{id}")
//    public ResponseEntity<Products> updateProduct(@PathVariable String id, @RequestBody Products updatedProduct) {
//        return productService.getProductById(id)
//                .map(existing -> {
//                    existing.setProductName(updatedProduct.getProductName());
//                    existing.setQuantity(updatedProduct.getQuantity());
//                    existing.setPrice(updatedProduct.getPrice());
//                    existing.setCategory(updatedProduct.getCategory());
//                    existing.setUser(updatedProduct.getUser());
//                    Products savedProduct = productService.createProduct(existing);
//                    return ResponseEntity.ok(savedProduct);
//                })
//                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
//    }

    // Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully with id: " + id);
    }
}

