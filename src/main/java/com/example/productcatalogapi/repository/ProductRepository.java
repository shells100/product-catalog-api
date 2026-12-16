package com.example.productcatalogapi.repository;

import com.example.productcatalogapi.model.Product;
import com.example.productcatalogapi.model.ProductCreateRequest;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    void save(ProductCreateRequest req);
    List<Product> findAll();
    Optional<List<Product>> findById(int id);
    void update(ProductCreateRequest req);
    void deleteById(int id);
    Optional<List<Product>> findByCategory(String category);
    List<String> getUsedCategories();
}
