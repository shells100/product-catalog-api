package com.example.productcatalogapi.repository;

import com.example.productcatalogapi.model.Product;
import com.example.productcatalogapi.model.ProductCreateRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PostgreProductRepository implements ProductRepository {
    private final JdbcTemplate jdbc;

    public PostgreProductRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void save(ProductCreateRequest req) {
        String sql = "INSERT INTO products (title, category, price, quantity) VALUES (?, ?, ?, ?)";

        jdbc.update(sql, req.title(), req.category(), req.price(), req.quantity());
    }

    @Override
    public List<Product> findAll() {
        String sql = "SELECT * FROM products";

        RowMapper<Product> mapper = (r, i) -> {
            Product object = new Product();

            object.setId(r.getInt("id"));
            object.setTitle(r.getString("title"));
            object.setCategory(r.getString("category"));
            object.setPrice(r.getBigDecimal("price"));
            object.setQuantity(r.getInt("quantity"));

            return object;
        };

        return jdbc.query(sql, mapper);
    }
}
