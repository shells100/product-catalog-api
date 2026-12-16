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
    private final List<String> usedCategories = new ArrayList<>();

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
        usedCategories.add(req.category());
    }

    @Override
    public List<Product> findAll() {
        String sql = "SELECT * FROM products";

        return jdbc.query(sql, mapper);
    }

    @Override
    public Optional<List<Product>> findById(int id) {
        String sql = "SELECT * FROM products" +
                " WHERE id = " + id;

        return Optional.of(jdbc.query(sql, mapper));
    }

    @Override
    public void update(ProductCreateRequest req) {
        String sql = "UPDATE products" +
                " SET title = ?, category = ?, price = ?, quantity = ?" +
                " WHERE title = ?";

        jdbc.update(sql, req.title(), req.category(), req.price(), req.quantity(), req.title());
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM products " +
                " WHERE id = " + id;

        jdbc.update(sql);
    }

    @Override
    public Optional<List<Product>> findByCategory(String category) {
        String sql = "SELECT * FROM products" +
                " WHERE category = ?";

        return Optional.of(jdbc.query(sql, mapper, category));
    }

    @Override
    public List<String> getUsedCategories() {
        return List.copyOf(usedCategories);
    }
}
