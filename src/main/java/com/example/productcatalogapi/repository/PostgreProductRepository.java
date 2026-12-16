package com.example.productcatalogapi.repository;

import com.example.productcatalogapi.model.Product;
import com.example.productcatalogapi.model.ProductCreateRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class PostgreProductRepository implements ProductRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Product> mapper;

    public PostgreProductRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.mapper = (r, i) -> {
            Product object = new Product();

            object.setId(r.getInt("id"));
            object.setTitle(r.getString("title"));
            object.setCategory(r.getString("category"));
            object.setPrice(r.getBigDecimal("price"));
            object.setQuantity(r.getInt("quantity"));

            return object;
        };
    }

    @Override
    public void save(ProductCreateRequest req) {
        String sql = "INSERT INTO products (title, category, price, quantity)" +
                " VALUES (?, ?, ?, ?)";

        jdbc.update(sql, req.title(), req.category(), req.price(), req.quantity());
    }

    @Override
    public List<Product> findAll() {
        String sql = "SELECT * FROM products";

        return jdbc.query(sql, mapper);
    }

    @Override
    public Optional<Product> findById(int id) {
        String sql = "SELECT * FROM products" +
                " WHERE id = " + id;
        var query = jdbc.query(sql, mapper);

        if (query.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.of(query.getFirst());
        }
    }

    @Override
    public int update(int id, ProductCreateRequest req) {
        String sql = "UPDATE products" +
                " SET title = ?, category = ?, price = ?, quantity = ?" +
                " WHERE id = ?";

        return jdbc.update(sql, req.title(), req.category(), req.price(), req.quantity(), id);
    }

    @Override
    public int deleteById(int id) {
        String sql = "DELETE FROM products " +
                " WHERE id = " + id;

        return jdbc.update(sql);
    }

    @Override
    public List<Product> findByCategory(String category) {
        String sql = "SELECT * FROM products" +
                " WHERE category = ?";

        return jdbc.query(sql, mapper, category);
    }
}
