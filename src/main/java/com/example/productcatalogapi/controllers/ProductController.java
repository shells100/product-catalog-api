package com.example.productcatalogapi.controllers;

import com.example.productcatalogapi.model.Product;
import com.example.productcatalogapi.model.ProductCreateRequest;
import com.example.productcatalogapi.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.showAllProducts());
    }

    @PostMapping("/products")
    public ResponseEntity<String> postProduct(@RequestBody ProductCreateRequest req) {
        service.addProduct(req);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Товар добавлен");
    }
}
