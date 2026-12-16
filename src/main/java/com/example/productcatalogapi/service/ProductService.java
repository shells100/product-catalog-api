package com.example.productcatalogapi.service;

import com.example.productcatalogapi.model.Product;
import com.example.productcatalogapi.model.ProductCreateRequest;
import com.example.productcatalogapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public void addProduct(ProductCreateRequest req) {
        repository.save(req);
    }

    public List<Product> showAllProducts() {
        return repository.findAll();
    }
}
