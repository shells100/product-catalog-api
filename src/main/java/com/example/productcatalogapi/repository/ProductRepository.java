package com.example.productcatalogapi.repository;

import com.example.productcatalogapi.model.Product;
import com.example.productcatalogapi.model.ProductCreateRequest;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    void save(ProductCreateRequest req);
    List<Product> findAll();
    Optional<Product> findById(int id);
    int update(int id, ProductCreateRequest req);
    int deleteById(int id);
    List<Product> findByCategory(String category);
}
