package com.example.productcatalogapi.repository;

import com.example.productcatalogapi.model.Product;
import com.example.productcatalogapi.model.ProductCreateRequest;

import java.util.List;

public interface ProductRepository {
    void save(ProductCreateRequest req);
    List<Product> findAll();
}
