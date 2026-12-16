package com.example.productcatalogapi.model;

import java.math.BigDecimal;

public record ProductCreateRequest(String title, String category, BigDecimal price, int quantity) {
}
