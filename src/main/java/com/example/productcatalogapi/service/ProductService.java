package com.example.productcatalogapi.service;

import com.example.productcatalogapi.exception.ProductNotFoundException;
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

    public Product getProductById(int id) {
        return repository.findById(id).orElseThrow(
                () -> new ProductNotFoundException("Продукта не существует"));
    }

    public void updateProduct(int id, ProductCreateRequest req) {
        if (repository.update(id, req) == 0) {
            throw new ProductNotFoundException("Продукт не существует");
        };
    }

    public void deleteProductById(int id) {
        if (repository.deleteById(id) == 0) {
            throw new ProductNotFoundException("Продукт не существует");
        };
    }

    public List<Product> findProductsByCategory(String category) {
        return repository.findByCategory(category);
    }
}
