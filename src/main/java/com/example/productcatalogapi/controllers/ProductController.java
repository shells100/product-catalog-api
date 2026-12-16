package com.example.productcatalogapi.controllers;

import com.example.productcatalogapi.model.Product;
import com.example.productcatalogapi.model.ProductCreateRequest;
import com.example.productcatalogapi.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/products/{id}")
    public ResponseEntity<List<Product>> getProductById(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getProductById(id));
    }

    @PutMapping("/products")
    public ResponseEntity<String> putProduct(@RequestBody ProductCreateRequest req) {
        service.updateProduct(req);

        return ResponseEntity.status(HttpStatus.OK)
                .body("Продукт обновлен");
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        service.deleteProductById(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body("Продукт удалён");
    }

    @GetMapping(path = "/products", params = "category")
    public ResponseEntity<List<Product>> getProductsByCategory(@RequestParam String category) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.findProductsByCategory(category));
    }
}
