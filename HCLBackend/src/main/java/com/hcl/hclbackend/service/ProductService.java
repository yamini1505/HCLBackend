
package com.hcl.hclbackend.service;

import com.hcl.hclbackend.model.Product;
import com.hcl.hclbackend.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Add Product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get Product By ID
    public Optional<Product> getProductById(Integer id) {
        return productRepository.findById(id);
    }

    // Update Product
    public Optional<Product> updateProduct(Integer id, Product product) {

        return productRepository.findById(id).map(existingProduct -> {

            existingProduct.setName(product.getName());
            existingProduct.setQty(product.getQty());
            existingProduct.setPrice(product.getPrice());

            return productRepository.save(existingProduct);
        });
    }

    // Delete Product
    public boolean deleteProduct(Integer id) {

        if (!productRepository.existsById(id)) {
            return false;
        }

        productRepository.deleteById(id);
        return true;
    }
}
