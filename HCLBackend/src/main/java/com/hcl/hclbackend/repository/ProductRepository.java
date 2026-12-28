package com.hcl.hclbackend.repository;

import com.hcl.hclbackend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}